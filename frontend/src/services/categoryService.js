import api from './api';

export const categoryService = {
  // Get all categories
  getAll: () => api.get('/categories'),
  
  // Get category by ID
  getById: (id) => api.get(`/categories/${id}`),
  
  // Create new category
  create: (name) => {
    // Your backend expects a string directly, not an object
    return api.post('/categories', name, {
      headers: {
        'Content-Type': 'application/json'
      }
    });
  },
  
  // Update category
  update: (id, name) => api.put(`/categories/${id}`, name),
  
  // Delete category
  delete: (id) => api.delete(`/categories/${id}`)
};