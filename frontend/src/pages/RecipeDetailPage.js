import React, { useState, useEffect, useCallback } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import { Container, Card, Button, Spinner, Alert, Badge } from 'react-bootstrap';
import { recipeService } from '../services/recipeService';

const RecipeDetailPage = () => {
  const { id } = useParams();
  const navigate = useNavigate();
  const [recipe, setRecipe] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  // Define fetchRecipe with useCallback to prevent unnecessary re-renders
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
  }, [id]); // Only recreate fetchRecipe when id changes

  // useEffect now depends on fetchRecipe (which is stable due to useCallback)
  useEffect(() => {
    fetchRecipe();
  }, [fetchRecipe]);

  const handleDelete = async () => {
    if (window.confirm('Are you sure you want to delete this recipe?')) {
      try {
        await recipeService.delete(id);
        navigate('/recipes');
      } catch (err) {
        alert('Failed to delete recipe');
      }
    }
  };

  const handleToggleFavorite = async () => {
    try {
      await recipeService.toggleFavorite(id);
      fetchRecipe(); // Refresh to show updated favorite status
    } catch (err) {
      console.error('Error toggling favorite:', err);
    }
  };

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
        <Button variant="primary" onClick={() => navigate('/recipes')}>
          Back to Recipes
        </Button>
      </Container>
    );
  }

  if (!recipe) {
    return (
      <Container>
        <Alert variant="warning">Recipe not found</Alert>
        <Button variant="primary" onClick={() => navigate('/recipes')}>
          Back to Recipes
        </Button>
      </Container>
    );
  }

  return (
    <Container>
      <Card className="shadow">
        <Card.Header className="bg-primary text-white d-flex justify-content-between align-items-center">
          <h2 className="mb-0">{recipe.title}</h2>
          <Button 
            variant="link" 
            onClick={handleToggleFavorite}
            className="text-warning fs-3 text-decoration-none p-0"
          >
            {recipe.favorite ? '★' : '☆'}
          </Button>
        </Card.Header>
        <Card.Body>
          {recipe.description && (
            <>
              <h5>Description</h5>
              <p className="lead mb-4">{recipe.description}</p>
            </>
          )}
          
          {recipe.categories && recipe.categories.length > 0 && (
            <>
              <h5>Categories</h5>
              <div className="mb-4">
                {recipe.categories.map((category) => (
                  <Badge key={category} bg="secondary" className="me-2 py-2 px-3">
                    {category}
                  </Badge>
                ))}
              </div>
            </>
          )}

          {recipe.instructions && (
            <>
              <h5>Instructions</h5>
              <p style={{ whiteSpace: 'pre-line' }} className="mb-4">{recipe.instructions}</p>
            </>
          )}

          {recipe.ingredients && recipe.ingredients.length > 0 && (
            <>
              <h5>Ingredients</h5>
              <ul className="mb-4">
                {recipe.ingredients.map((ingredient, index) => (
                  <li key={index}>
                    {ingredient.quantity} {ingredient.unit} {ingredient.ingredientName}
                  </li>
                ))}
              </ul>
            </>
          )}

          <div className="row mt-4">
            <div className="col-md-4">
              <strong>Prep Time:</strong> {recipe.prepTime || 0} min
            </div>
            <div className="col-md-4">
              <strong>Cook Time:</strong> {recipe.cookTime || 0} min
            </div>
            <div className="col-md-4">
              <strong>Servings:</strong> {recipe.servings || 1}
            </div>
          </div>
        </Card.Body>
        <Card.Footer className="d-flex gap-2">
          <Button variant="primary" onClick={() => navigate(`/edit-recipe/${recipe.id}`)}>
            Edit Recipe
          </Button>
          <Button variant="danger" onClick={handleDelete}>
            Delete Recipe
          </Button>
          <Button variant="secondary" onClick={() => navigate('/recipes')}>
            Back to Recipes
          </Button>
        </Card.Footer>
      </Card>
    </Container>
  );
};

export default RecipeDetailPage;