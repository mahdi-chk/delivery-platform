import api from './api';

/**
 * Service pour les commandes
 */
const commandeService = {
  /**
   * Crée une nouvelle commande
   */
  createCommande: async (commandeData) => {
    try {
      const response = await api.post('/delivery/commandes', commandeData);
      return response.data;
    } catch (error) {
      throw error;
    }
  },

  /**
   * Récupère le suivi d'une commande
   */
  getSuiviCommande: async (commandeId) => {
    try {
      const response = await api.get(`/delivery/commandes/${commandeId}/suivi`);
      return response.data;
    } catch (error) {
      throw error;
    }
  },

  /**
   * Récupère l'historique des commandes d'un client
   */
  getHistoriqueCommandes: async (clientNom) => {
    try {
      const response = await api.get('/delivery/commandes/historique', {
        params: { clientNom },
      });
      return response.data;
    } catch (error) {
      throw error;
    }
  },
};

export default commandeService;