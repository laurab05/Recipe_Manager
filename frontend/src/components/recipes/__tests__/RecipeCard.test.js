import React from 'react';
import { render, screen, fireEvent } from '@testing-library/react';
import { BrowserRouter } from 'react-router-dom';
import RecipeCard from '../RecipeCard';

const mockRecipe = {
  id: 1,
  title: 'Test Recipe',
  description: 'Test Description',
  categories: ['Italian'],
  favorite: false
};

const mockOnDelete = jest.fn();
const mockOnToggleFavorite = jest.fn();

describe('RecipeCard Component', () => {
  test('renders recipe title', () => {
    render(
      <BrowserRouter>
        <RecipeCard 
          recipe={mockRecipe} 
          onDelete={mockOnDelete} 
          onToggleFavorite={mockOnToggleFavorite} 
        />
      </BrowserRouter>
    );
    expect(screen.getByText('Test Recipe')).toBeInTheDocument();
  });

  test('displays category badge', () => {
    render(
      <BrowserRouter>
        <RecipeCard 
          recipe={mockRecipe} 
          onDelete={mockOnDelete} 
          onToggleFavorite={mockOnToggleFavorite} 
        />
      </BrowserRouter>
    );
    expect(screen.getByText('Italian')).toBeInTheDocument();
  });

  test('shows favorite button', () => {
    render(
      <BrowserRouter>
        <RecipeCard 
          recipe={mockRecipe} 
          onDelete={mockOnDelete} 
          onToggleFavorite={mockOnToggleFavorite} 
        />
      </BrowserRouter>
    );
    expect(screen.getByText('☆')).toBeInTheDocument();
  });

  test('calls onDelete when delete button clicked', () => {
    render(
      <BrowserRouter>
        <RecipeCard 
          recipe={mockRecipe} 
          onDelete={mockOnDelete} 
          onToggleFavorite={mockOnToggleFavorite} 
        />
      </BrowserRouter>
    );
    const deleteButton = screen.getByText('Delete');
    fireEvent.click(deleteButton);
    expect(mockOnDelete).toHaveBeenCalledWith(1);
  });

  test('has view details link', () => {
    render(
      <BrowserRouter>
        <RecipeCard 
          recipe={mockRecipe} 
          onDelete={mockOnDelete} 
          onToggleFavorite={mockOnToggleFavorite} 
        />
      </BrowserRouter>
    );
    expect(screen.getByText('View Details')).toBeInTheDocument();
  });
});