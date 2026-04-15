import React from 'react';
import { Row, Col, Alert } from 'react-bootstrap';
import RecipeCard from './RecipeCard';

const RecipeList = ({ recipes, onDelete, onToggleFavorite }) => {
  if (!recipes || recipes.length === 0) {
    return <Alert variant="info">No recipes found. Create your first recipe!</Alert>;
  }

  return (
    <Row xs={1} md={2} lg={3} className="g-4">
      {recipes.map((recipe) => (
        <Col key={recipe.id}>
          <RecipeCard 
            recipe={recipe}
            onDelete={onDelete}
            onToggleFavorite={onToggleFavorite}
          />
        </Col>
      ))}
    </Row>
  );
};

export default RecipeList;