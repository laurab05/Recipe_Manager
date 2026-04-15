import React, { useState, useEffect } from 'react';
import { ListGroup, Button, Form, Alert, Spinner } from 'react-bootstrap';
import { categoryService } from '../services/categoryService';

const CategoriesPage = () => {
  const [categories, setCategories] = useState([]);
  const [newCategory, setNewCategory] = useState('');
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [editingId, setEditingId] = useState(null);
  const [editName, setEditName] = useState('');

  useEffect(() => {
    fetchCategories();
  }, []);

  const fetchCategories = async () => {
    try {
      setLoading(true);
      const response = await categoryService.getAll();
      setCategories(response.data);
      setError(null);
    } catch (err) {
      setError('Failed to load categories');
    } finally {
      setLoading(false);
    }
  };

  const handleAddCategory = async (e) => {
    e.preventDefault();
    if (!newCategory.trim()) return;
    
    try {
      await categoryService.create(newCategory);
      setNewCategory('');
      fetchCategories();
    } catch (err) {
      setError('Failed to add category');
    }
  };

  const handleDelete = async (id) => {
    if (window.confirm('Delete this category?')) {
      try {
        await categoryService.delete(id);
        fetchCategories();
      } catch (err) {
        setError('Failed to delete category');
      }
    }
  };

  const handleEdit = (category) => {
    setEditingId(category.id);
    setEditName(category.name);
  };

  const handleUpdate = async (id) => {
    try {
      await categoryService.update(id, editName);
      setEditingId(null);
      fetchCategories();
    } catch (err) {
      setError('Failed to update category');
    }
  };

  if (loading) return <Spinner animation="border" />;

  return (
    <div>
      <h2>Categories</h2>
      {error && <Alert variant="danger">{error}</Alert>}
      
      <Form onSubmit={handleAddCategory} className="mb-4">
        <Form.Group>
          <Form.Control
            type="text"
            placeholder="New category name"
            value={newCategory}
            onChange={(e) => setNewCategory(e.target.value)}
          />
        </Form.Group>
        <Button type="submit" className="mt-2">Add Category</Button>
      </Form>

      <ListGroup>
        {categories.map(cat => (
          <ListGroup.Item key={cat.id} className="d-flex justify-content-between">
            {editingId === cat.id ? (
              <>
                <Form.Control
                  value={editName}
                  onChange={(e) => setEditName(e.target.value)}
                />
                <div>
                  <Button size="sm" onClick={() => handleUpdate(cat.id)}>Save</Button>
                  <Button size="sm" variant="secondary" onClick={() => setEditingId(null)}>Cancel</Button>
                </div>
              </>
            ) : (
              <>
                <span>{cat.name}</span>
                <div>
                  <Button size="sm" variant="warning" onClick={() => handleEdit(cat)}>Edit</Button>
                  <Button size="sm" variant="danger" onClick={() => handleDelete(cat.id)}>Delete</Button>
                </div>
              </>
            )}
          </ListGroup.Item>
        ))}
      </ListGroup>
    </div>
  );
};

export default CategoriesPage;