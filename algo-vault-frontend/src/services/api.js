import axios from 'axios';

const API_BASE_URL = process.env.REACT_APP_API_URL || 'http://localhost:8080/api';

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Add token to requests if it exists
api.interceptors.request.use(
  config => {
    const token = localStorage.getItem('authToken');
    if (token) {
      config.headers.Authorization = `Bearer ${token}`;
    }
    return config;
  },
  error => Promise.reject(error)
);

// Handle responses
api.interceptors.response.use(
  response => response,
  error => {
    if (error.response?.status === 401) {
      localStorage.removeItem('authToken');
      window.location.href = '/login';
    }
    return Promise.reject(error);
  }
);

export const submissionAPI = {
  submitSolution: (userId, algorithmId, solutionCode, timeComplexity, spaceComplexity, notes) =>
    api.post('/submissions/submit', {
      userId,
      algorithmId,
      solutionCode,
      timeComplexity,
      spaceComplexity,
      notes,
    }),
  getUserSubmissions: (userId) => api.get(`/submissions/user/${userId}`),
  getSubmission: (submissionId) => api.get(`/submissions/${submissionId}`),
  updateStatus: (submissionId, status) => api.put(`/submissions/${submissionId}/status?status=${status}`),
};

export const algorithmAPI = {
  getAllAlgorithms: () => api.get('/algorithms'),
  getAlgorithmById: (id) => api.get(`/algorithms/${id}`),
  getAlgorithmsByCategory: (category) => api.get(`/algorithms/category/${category}`),
  getAlgorithmsByDifficulty: (difficulty) => api.get(`/algorithms/difficulty/${difficulty}`),
  searchAlgorithms: (query) => api.get(`/algorithms/search?query=${query}`),
  createAlgorithm: (algorithm) => api.post('/algorithms', algorithm),
};

export const analyticsAPI = {
  getProgressAnalytics: (userId) => api.get(`/analytics/progress/${userId}`),
};

export default api;
