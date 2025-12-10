import React, { createContext, useContext, useState, useEffect } from 'react';

const PanierContext = createContext();

export const usePanier = () => {
  const context = useContext(PanierContext);
  if (!context) {
    throw new Error('usePanier must be used within PanierProvider');
  }
  return context;
};

export const PanierProvider = ({ children }) => {
  const [panier, setPanier] = useState([]);
  const [restaurant, setRestaurant] = useState(null);

  // Charger le panier depuis localStorage au démarrage
  useEffect(() => {
    const savedPanier = localStorage.getItem('panier');
    const savedRestaurant = localStorage.getItem('restaurant');
    
    if (savedPanier) {
      setPanier(JSON.parse(savedPanier));
    }
    if (savedRestaurant) {
      setRestaurant(JSON.parse(savedRestaurant));
    }
  }, []);

  // Sauvegarder le panier dans localStorage
  useEffect(() => {
    localStorage.setItem('panier', JSON.stringify(panier));
    if (restaurant) {
      localStorage.setItem('restaurant', JSON.stringify(restaurant));
    }
  }, [panier, restaurant]);

  /**
   * Ajoute un plat au panier
   */
  const ajouterAuPanier = (plat, restaurantInfo) => {
    // Si changement de restaurant, vider le panier
    if (restaurant && restaurant.id !== restaurantInfo.id) {
      const confirmChange = window.confirm(
        'Changer de restaurant videra votre panier actuel. Continuer ?'
      );
      if (!confirmChange) return;
      setPanier([]);
    }

    setRestaurant(restaurantInfo);

    const existingItem = panier.find((item) => item.id === plat.id);

    if (existingItem) {
      // Augmenter la quantité
      setPanier(
        panier.map((item) =>
          item.id === plat.id
            ? { ...item, quantite: item.quantite + 1 }
            : item
        )
      );
    } else {
      // Ajouter un nouveau plat
      setPanier([...panier, { ...plat, quantite: 1 }]);
    }
  };

  /**
   * Retire un plat du panier
   */
  const retirerDuPanier = (platId) => {
    const existingItem = panier.find((item) => item.id === platId);

    if (existingItem.quantite > 1) {
      // Diminuer la quantité
      setPanier(
        panier.map((item) =>
          item.id === platId
            ? { ...item, quantite: item.quantite - 1 }
            : item
        )
      );
    } else {
      // Retirer complètement
      setPanier(panier.filter((item) => item.id !== platId));
    }
  };

  /**
   * Supprime un plat du panier
   */
  const supprimerDuPanier = (platId) => {
    setPanier(panier.filter((item) => item.id !== platId));
  };

  /**
   * Vide le panier
   */
  const viderPanier = () => {
    setPanier([]);
    setRestaurant(null);
    localStorage.removeItem('panier');
    localStorage.removeItem('restaurant');
  };

  /**
   * Calcule le total du panier
   */
  const calculerTotal = () => {
    return panier.reduce((total, item) => {
      return total + item.prix * item.quantite;
    }, 0);
  };

  /**
   * Compte le nombre total d'articles
   */
  const compterArticles = () => {
    return panier.reduce((total, item) => total + item.quantite, 0);
  };

  const value = {
    panier,
    restaurant,
    ajouterAuPanier,
    retirerDuPanier,
    supprimerDuPanier,
    viderPanier,
    calculerTotal,
    compterArticles,
  };

  return (
    <PanierContext.Provider value={value}>
      {children}
    </PanierContext.Provider>
  );
};