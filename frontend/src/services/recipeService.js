import api from './api';

export const recipeService = {
  // Get all recipes
  getAll: () => api.get('/recipes'),
  
  // Get recipe by ID
  getById: (id) => api.get(`/recipes/${id}`),
  
  // Create new recipe
  create: (recipeData) => api.post('/recipes', recipeData),
  
  // Update recipe
  update: (id, recipeData) => api.put(`/recipes/${id}`, recipeData),
  
  // Delete recipe
  delete: (id) => api.delete(`/recipes/${id}`),
  
  // Toggle favorite
  toggleFavorite: (id) => api.patch(`/recipes/${id}/favorite`),
  
  // Get favorite recipes
  getFavorites: () => api.get('/recipes/favorites'),
  
  // Search recipes
  search: (keyword) => api.get(`/recipes/search?keyword=${keyword}`),
  
  // Get recipes by category
  getByCategory: (categoryId) => api.get(`/recipes/category/${categoryId}`),
  
  // Get random recipe - THIS WAS MISSING
  getRandom: () => api.get('/recipes/random')
};