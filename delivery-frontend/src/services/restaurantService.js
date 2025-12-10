import api from './api';

/**
 * Service pour les restaurants
 */
const restaurantService = {
  /**
   * Récupère tous les restaurants disponibles
   */
  getAllRestaurants: async () => {
    try {
      const response = await api.get('/delivery/restaurants');
      return response.data;
    } catch (error) {
      throw error;
    }
  },

  /**
   * Récupère un restaurant avec son menu
   */
  getRestaurantMenu: async (restaurantId) => {
    try {
      const response = await api.get(`/delivery/restaurants/${restaurantId}/menu`);
      return response.data;
    } catch (error) {
      throw error;
    }
  },
};

export default restaurantService;