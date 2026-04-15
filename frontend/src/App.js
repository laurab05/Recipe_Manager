import React from 'react';
import { BrowserRouter as Router, Routes, Route, Link } from 'react-router-dom';
import { Navbar, Nav, Container, Button } from 'react-bootstrap';
import 'bootstrap/dist/css/bootstrap.min.css';

// Importiere alle Komponenten
import { AuthProvider, useAuth } from './context/AuthContext';
import Login from './components/auth/Login';
import Register from './components/auth/Register';
import PrivateRoute from './components/auth/PrivateRoute';

// Page Imports
import HomePage from './pages/HomePage';
import RecipesPage from './pages/RecipesPage';
import AddRecipePage from './pages/AddRecipePage';
import CategoriesPage from './pages/CategoriesPage';
import RecipeDetailPage from './pages/RecipeDetailPage';
import EditRecipePage from './pages/EditRecipePage';

// Navigation Komponente (useAuth wird hier immer aufgerufen, nie bedingt)
const Navigation = () => {
  const { user, logout } = useAuth(); // Immer aufrufen, nie bedingt!

  return (
    <Navbar bg="dark" variant="dark" expand="lg">
      <Container>
        <Navbar.Brand as={Link} to="/">🍳 Recipe Manager</Navbar.Brand>
        <Navbar.Toggle aria-controls="basic-navbar-nav" />
        <Navbar.Collapse id="basic-navbar-nav">
          <Nav className="me-auto">
            <Nav.Link as={Link} to="/">Home</Nav.Link>
            {user && (
              <>
                <Nav.Link as={Link} to="/recipes">Recipes</Nav.Link>
                <Nav.Link as={Link} to="/add-recipe">Add Recipe</Nav.Link>
                <Nav.Link as={Link} to="/categories">Categories</Nav.Link>
              </>
            )}
          </Nav>
          <Nav>
            {user ? (
              <>
                <Navbar.Text className="me-3">👤 {user.username}</Navbar.Text>
                <Button variant="outline-light" size="sm" onClick={logout}>Logout</Button>
              </>
            ) : (
              <>
                <Nav.Link as={Link} to="/login">Login</Nav.Link>
                <Nav.Link as={Link} to="/register">Register</Nav.Link>
              </>
            )}
          </Nav>
        </Navbar.Collapse>
      </Container>
    </Navbar>
  );
};

// Haupt-App Komponente
function App() {
  return (
    <Router>
      <AuthProvider>
        <div className="App d-flex flex-column min-vh-100">
          <Navigation />
          
          <Container className="flex-grow-1 mt-4">
            <Routes>
              {/* Öffentliche Routen */}
              <Route path="/" element={<HomePage />} />
              <Route path="/login" element={<Login />} />
              <Route path="/register" element={<Register />} />
              
              {/* Geschützte Routen */}
              <Route path="/recipes" element={
                <PrivateRoute>
                  <RecipesPage />
                </PrivateRoute>
              } />
              <Route path="/recipes/:id" element={
                <PrivateRoute>
                  <RecipeDetailPage />
                </PrivateRoute>
              } />
              <Route path="/add-recipe" element={
                <PrivateRoute>
                  <AddRecipePage />
                </PrivateRoute>
              } />
              <Route path="/edit-recipe/:id" element={
                <PrivateRoute>
                  <EditRecipePage />
                </PrivateRoute>
              } />
              <Route path="/categories" element={
                <PrivateRoute>
                  <CategoriesPage />
                </PrivateRoute>
              } />
            </Routes>
          </Container>

          <footer className="bg-dark text-white text-center py-3 mt-4">
            <Container>
              <small>© 2026 Recipe Manager - M294 Project</small>
            </Container>
          </footer>
        </div>
      </AuthProvider>
    </Router>
  );
}

export default App;