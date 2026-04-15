import api from './api';

export const authService = {
  login: async (username, password) => {
    const response = await api.post('/auth/login', { username, password });
    const { token, username: userName, email } = response.data;
    localStorage.setItem('token', token);
    localStorage.setItem('username', userName);
    api.defaults.headers.common['Authorization'] = `Bearer ${token}`;
    return response.data;
  },

  register: async (username, email, password) => {
    const response = await api.post('/auth/register', { username, email, password });
    const { token, username: userName, email: userEmail } = response.data;
    localStorage.setItem('token', token);
    localStorage.setItem('username', userName);
    api.defaults.headers.common['Authorization'] = `Bearer ${token}`;
    return response.data;
  },

  logout: () => {
    localStorage.removeItem('token');
    localStorage.removeItem('username');
    delete api.defaults.headers.common['Authorization'];
  },

  getCurrentUser: () => {
    const token = localStorage.getItem('token');
    const username = localStorage.getItem('username');
    if (token && username) {
      api.defaults.headers.common['Authorization'] = `Bearer ${token}`;
      return { username };
    }
    return null;
  }
};