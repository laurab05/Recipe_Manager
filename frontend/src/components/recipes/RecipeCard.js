import React from 'react';
import { Card, Button, Badge } from 'react-bootstrap';
import { Link } from 'react-router-dom';

const RecipeCard = ({ recipe, onDelete, onToggleFavorite }) => {
  const totalTime = (recipe.prepTime || 0) + (recipe.cookTime || 0);

  return (
    <Card className="h-100 shadow-sm">
      <Card.Body>
        <div className="d-flex justify-content-between align-items-start">
          <Card.Title>{recipe.title}</Card.Title>
          <Button
            variant="link"
            onClick={() => onToggleFavorite(recipe.id)}
            className="p-0 text-warning fs-4 text-decoration-none"
          >
            {recipe.favorite ? '★' : '☆'}
          </Button>
        </div>
        
        <Card.Text className="text-muted">
          {recipe.description?.substring(0, 100)}
          {recipe.description?.length > 100 ? '...' : ''}
        </Card.Text>

        {recipe.categories && recipe.categories.length > 0 && (
          <div className="mb-2">
            {recipe.categories.map((category) => (
              <Badge key={category} bg="secondary" className="me-1">
                {category}
              </Badge>
            ))}
          </div>
        )}

        {totalTime > 0 && (
          <div className="mb-2">
            <small className="text-muted">
              ⏱️ {totalTime} minutes
            </small>
          </div>
        )}

        {recipe.servings && (
          <div className="mb-3">
            <small className="text-muted">
              👥 {recipe.servings} servings
            </small>
          </div>
        )}

        <div className="d-flex justify-content-between align-items-center mt-3">
          <Link to={`/recipes/${recipe.id}`}>
            <Button variant="outline-primary" size="sm">View Details</Button>
          </Link>
          <Button 
            variant="outline-danger" 
            size="sm"
            onClick={() => onDelete(recipe.id)}
          >
            Delete
          </Button>
        </div>
      </Card.Body>
    </Card>
  );
};

export default RecipeCard;