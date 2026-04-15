import React, { useState } from 'react';
import { Form, Button, Container, Row, Col, Alert } from 'react-bootstrap';
import { useNavigate } from 'react-router-dom';
import { recipeService } from '../../services/recipeService';

const RecipeForm = ({ initialData = {}, isEdit = false }) => {
  const navigate = useNavigate();
  const [formData, setFormData] = useState({
    title: initialData.title || '',
    description: initialData.description || '',
    instructions: initialData.instructions || '',
    prepTime: initialData.prepTime || 0,
    cookTime: initialData.cookTime || 0,
    servings: initialData.servings || 1,
    categories: initialData.categories || [],
    ingredients: initialData.ingredients || []
  });
  const [errors, setErrors] = useState({});
  const [submitError, setSubmitError] = useState('');
  const [loading, setLoading] = useState(false);

  const handleChange = (e) => {
    const { name, value } = e.target;
    setFormData(prev => ({
      ...prev,
      [name]: value
    }));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    
    // Simple validation
    const newErrors = {};
    if (!formData.title) newErrors.title = 'Title is required';
    if (!formData.instructions) newErrors.instructions = 'Instructions are required';
    
    if (Object.keys(newErrors).length > 0) {
      setErrors(newErrors);
      return;
    }

    setLoading(true);
    try {
      if (isEdit) {
        await recipeService.update(initialData.id, formData);
      } else {
        await recipeService.create(formData);
      }
      navigate('/recipes');
    } catch (error) {
      setSubmitError('Failed to save recipe. Please try again.');
    } finally {
      setLoading(false);
    }
  };

  return (
    <Container>
      <h2>{isEdit ? 'Edit Recipe' : 'Add New Recipe'}</h2>
      {submitError && <Alert variant="danger">{submitError}</Alert>}
      
      <Form onSubmit={handleSubmit}>
        <Form.Group className="mb-3">
          <Form.Label>Title *</Form.Label>
          <Form.Control
            type="text"
            name="title"
            value={formData.title}
            onChange={handleChange}
            isInvalid={!!errors.title}
          />
          <Form.Control.Feedback type="invalid">
            {errors.title}
          </Form.Control.Feedback>
        </Form.Group>

        <Form.Group className="mb-3">
          <Form.Label>Description</Form.Label>
          <Form.Control
            as="textarea"
            rows={3}
            name="description"
            value={formData.description}
            onChange={handleChange}
          />
        </Form.Group>

        <Form.Group className="mb-3">
          <Form.Label>Instructions *</Form.Label>
          <Form.Control
            as="textarea"
            rows={5}
            name="instructions"
            value={formData.instructions}
            onChange={handleChange}
            isInvalid={!!errors.instructions}
          />
          <Form.Control.Feedback type="invalid">
            {errors.instructions}
          </Form.Control.Feedback>
        </Form.Group>

        <Row>
          <Col md={4}>
            <Form.Group className="mb-3">
              <Form.Label>Prep Time (min)</Form.Label>
              <Form.Control
                type="number"
                name="prepTime"
                value={formData.prepTime}
                onChange={handleChange}
              />
            </Form.Group>
          </Col>
          <Col md={4}>
            <Form.Group className="mb-3">
              <Form.Label>Cook Time (min)</Form.Label>
              <Form.Control
                type="number"
                name="cookTime"
                value={formData.cookTime}
                onChange={handleChange}
              />
            </Form.Group>
          </Col>
          <Col md={4}>
            <Form.Group className="mb-3">
              <Form.Label>Servings</Form.Label>
              <Form.Control
                type="number"
                name="servings"
                value={formData.servings}
                onChange={handleChange}
              />
            </Form.Group>
          </Col>
        </Row>

        <Form.Group className="mb-3">
          <Form.Label>Categories (comma-separated)</Form.Label>
          <Form.Control
            type="text"
            name="categories"
            value={formData.categories.join(', ')}
            onChange={(e) => setFormData({
              ...formData,
              categories: e.target.value.split(',').map(c => c.trim()).filter(c => c)
            })}
            placeholder="e.g., Italian, Dessert, Vegetarian"
          />
        </Form.Group>

        <div className="d-flex gap-2">
          <Button type="submit" variant="primary" disabled={loading}>
            {loading ? 'Saving...' : (isEdit ? 'Update Recipe' : 'Create Recipe')}
          </Button>
          <Button variant="secondary" onClick={() => navigate('/recipes')}>
            Cancel
          </Button>
        </div>
      </Form>
    </Container>
  );
};

export default RecipeForm;