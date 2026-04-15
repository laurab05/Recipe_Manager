import React, { useState, useEffect } from 'react';
import { Container, Row, Col, Form, Button, Spinner, Alert } from 'react-bootstrap';
import RecipeList from '../components/recipes/RecipeList';
import { recipeService } from '../services/recipeService';

const RecipesPage = () => {
  const [recipes, setRecipes] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [searchTerm, setSearchTerm] = useState('');

  useEffect(() => {
    fetchRecipes();
  }, []);

  const fetchRecipes = async () => {
    try {
      setLoading(true);
      const response = await recipeService.getAll();
      setRecipes(response.data);
      setError(null);
    } catch (err) {
      setError('Failed to load recipes. Please try again later.');
    } finally {
      setLoading(false);
    }
  };

  const handleSearch = async () => {
    if (!searchTerm.trim()) {
      fetchRecipes();
      return;
    }
    
    try {
      setLoading(true);
      const response = await recipeService.search(searchTerm);
      setRecipes(response.data);
      setError(null);
    } catch (err) {
      setError('Search failed. Please try again.');
    } finally {
      setLoading(false);
    }
  };

  const handleDelete = async (id) => {
    if (window.confirm('Are you sure you want to delete this recipe?')) {
      try {
        await recipeService.delete(id);
        setRecipes(recipes.filter(recipe => recipe.id !== id));
      } catch (err) {
        alert('Failed to delete recipe');
      }
    }
  };

  const handleToggleFavorite = async (id) => {
    try {
      const response = await recipeService.toggleFavorite(id);
      setRecipes(recipes.map(recipe => 
        recipe.id === id ? response.data : recipe
      ));
    } catch (err) {
      console.error('Error toggling favorite:', err);
    }
  };

  if (loading && recipes.length === 0) {
    return (
      <div className="text-center mt-5">
        <Spinner animation="border" variant="primary" />
        <p className="mt-2">Loading recipes...</p>
      </div>
    );
  }

  return (
    <Container>
      <h1 className="mb-4">Recipes</h1>
      
      <Row className="mb-4">
        <Col md={8}>
          <Form.Control
            type="text"
            placeholder="Search recipes..."
            value={searchTerm}
            onChange={(e) => setSearchTerm(e.target.value)}
            onKeyPress={(e) => e.key === 'Enter' && handleSearch()}
          />
        </Col>
        <Col md={4}>
          <Button variant="primary" onClick={handleSearch} className="w-100">
            Search
          </Button>
        </Col>
      </Row>

      {error && <Alert variant="danger">{error}</Alert>}

      <RecipeList 
        recipes={recipes}
        onDelete={handleDelete}
        onToggleFavorite={handleToggleFavorite}
      />
    </Container>
  );
};

export default RecipesPage;