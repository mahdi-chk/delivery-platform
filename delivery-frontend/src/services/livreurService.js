import api from './api';

/**
 * Service pour les livreurs
 */
const livreurService = {
  /**
   * Récupère tous les livreurs
   */
  getAllLivreurs: async () => {
    try {
      const response = await api.get('/livreurs');
      return response.data;
    } catch (error) {
      throw error;
    }
  },

  /**
   * Récupère un livreur par son ID
   */
  getLivreur: async (livreurId) => {
    try {
      const response = await api.get(`/livreurs/${livreurId}`);
      return response.data;
    } catch (error) {
      throw error;
    }
  },

  /**
   * Toggle la disponibilité d'un livreur
   */
  toggleDisponibilite: async (livreurId) => {
    try {
      const response = await api.patch(`/livreurs/${livreurId}/toggle-disponibilite`);
      return response.data;
    } catch (error) {
      throw error;
    }
  },

  /**
   * Récupère les commandes d'un livreur
   */
  getCommandesLivreur: async (livreurId) => {
    try {
      const response = await api.get(`/commandes/livreur/${livreurId}`);
      return response.data;
    } catch (error) {
      throw error;
    }
  },

  /**
   * Met à jour le statut d'une commande
   */
  updateStatutCommande: async (commandeId, statut) => {
    try {
      const response = await api.patch(
        `/commandes/${commandeId}/statut`,
        null,
        { params: { statut } }
      );
      return response.data;
    } catch (error) {
      throw error;
    }
  },
};

export default livreurService;