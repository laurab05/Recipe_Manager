import React, { useState, useEffect } from 'react';
import { Container, Row, Col, Card, Button } from 'react-bootstrap';
import { Link } from 'react-router-dom';
import { recipeService } from '../services/recipeService';

const HomePage = () => {
  const [randomRecipe, setRandomRecipe] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchRandomRecipe();
  }, []);

  const fetchRandomRecipe = async () => {
    try {
      const response = await recipeService.getRandom();
      setRandomRecipe(response.data);
    } catch (error) {
      console.error('Error fetching random recipe:', error);
    } finally {
      setLoading(false);
    }
  };

  return (
    <Container>
      <Row className="text-center mb-5">
        <Col>
          <h1 className="display-4">Welcome to Recipe Manager</h1>
          <p className="lead">
            Organize, discover, and share your favorite recipes
          </p>
        </Col>
      </Row>

      <Row className="mb-4">
        <Col md={4}>
          <Card className="h-100 shadow-sm">
            <Card.Body className="text-center">
              <Card.Title>📖 Browse Recipes</Card.Title>
              <Card.Text>
                Explore our collection of delicious recipes
              </Card.Text>
              <Button as={Link} to="/recipes" variant="primary">
                View Recipes
              </Button>
            </Card.Body>
          </Card>
        </Col>
        <Col md={4}>
          <Card className="h-100 shadow-sm">
            <Card.Body className="text-center">
              <Card.Title>➕ Add Recipe</Card.Title>
              <Card.Text>
                Share your own culinary creations
              </Card.Text>
              <Button as={Link} to="/add-recipe" variant="success">
                Add Recipe
              </Button>
            </Card.Body>
          </Card>
        </Col>
        <Col md={4}>
          <Card className="h-100 shadow-sm">
            <Card.Body className="text-center">
              <Card.Title>🏷️ Categories</Card.Title>
              <Card.Text>
                Browse recipes by category
              </Card.Text>
              <Button as={Link} to="/categories" variant="info">
                View Categories
              </Button>
            </Card.Body>
          </Card>
        </Col>
      </Row>

      {!loading && randomRecipe && (
        <Row className="mt-5">
          <Col>
            <Card className="shadow-lg border-primary">
              <Card.Header className="bg-primary text-white">
                <h4 className="mb-0">🎲 Random Recipe of the Day</h4>
              </Card.Header>
              <Card.Body>
                <h3>{randomRecipe.title}</h3>
                <p>{randomRecipe.description}</p>
                <Button as={Link} to={`/recipes/${randomRecipe.id}`} variant="outline-primary">
                  View Recipe
                </Button>
              </Card.Body>
            </Card>
          </Col>
        </Row>
      )}
    </Container>
  );
};

export default HomePage;