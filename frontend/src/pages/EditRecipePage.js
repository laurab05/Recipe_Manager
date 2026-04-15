import React, { useState, useEffect, useCallback } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import { Container, Spinner, Alert } from 'react-bootstrap';
import RecipeForm from '../components/recipes/RecipeForm';
import { recipeService } from '../services/recipeService';

const EditRecipePage = () => {
  const { id } = useParams();
  const navigate = useNavigate();
  const [recipe, setRecipe] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  // Define fetchRecipe with useCallback
  const fetchRecipe = useCallback(async () => {
    try {
      setLoading(true);
      const response = await recipeService.getById(id);
      setRecipe(response.data);
      setError(null);
    } catch (err) {
      setError('Failed to load recipe. Make sure the backend is running.');
      console.error('Error fetching recipe:', err);
    } finally {
      setLoading(false);
    }
  }, [id]); // Only recreate when id changes

  // useEffect depends on fetchRecipe
  useEffect(() => {
    fetchRecipe();
  }, [fetchRecipe]);

  if (loading) {
    return (
      <div className="text-center mt-5">
        <Spinner animation="border" variant="primary" />
        <p className="mt-2">Loading recipe...</p>
      </div>
    );
  }

  if (error) {
    return (
      <Container>
        <Alert variant="danger">{error}</Alert>
        <button className="btn btn-primary" onClick={() => navigate('/recipes')}>
          Back to Recipes
        </button>
      </Container>
    );
  }

  if (!recipe) {
    return (
      <Container>
        <Alert variant="warning">Recipe not found</Alert>
        <button className="btn btn-primary" onClick={() => navigate('/recipes')}>
          Back to Recipes
        </button>
      </Container>
    );
  }

  return (
    <Container>
      <h1 className="mb-4">Edit Recipe</h1>
      <RecipeForm initialData={recipe} isEdit={true} />
    </Container>
  );
};

export default EditRecipePage;