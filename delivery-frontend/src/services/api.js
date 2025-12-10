import axios from 'axios';

/**
 * Configuration Axios pour communiquer avec le Gateway
 */
const api = axios.create({
  baseURL: 'http://localhost:8083/api', // ✅ Vérifiez cette URL
  timeout: 10000,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Intercepteur pour gérer les erreurs
api.interceptors.response.use(
  (response) => response,
  (error) => {
    console.error('❌ API Error:', error);
    
    if (error.response) {
      // Erreur de réponse du serveur
      console.error('Response data:', error.response.data);
      console.error('Response status:', error.response.status);
      const message = error.response.data?.message || 'Une erreur est survenue';
      return Promise.reject(new Error(message));
    } else if (error.request) {
      // Pas de réponse du serveur
      console.error('No response received:', error.request);
      return Promise.reject(new Error('Impossible de contacter le serveur. Vérifiez que le backend est démarré.'));
    } else {
      console.error('Error:', error.message);
      return Promise.reject(error);
    }
  }
);

export default api;