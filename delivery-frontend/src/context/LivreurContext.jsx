import React, { createContext, useContext, useState, useEffect } from 'react';

const LivreurContext = createContext();

export const useLivreur = () => {
  const context = useContext(LivreurContext);
  if (!context) {
    throw new Error('useLivreur must be used within LivreurProvider');
  }
  return context;
};

export const LivreurProvider = ({ children }) => {
  const [livreur, setLivreur] = useState(null);
  const [isAuthenticated, setIsAuthenticated] = useState(false);

  // Charger le livreur depuis localStorage
  useEffect(() => {
    const savedLivreur = localStorage.getItem('livreur');
    if (savedLivreur) {
      setLivreur(JSON.parse(savedLivreur));
      setIsAuthenticated(true);
    }
  }, []);

  /**
   * Connecte un livreur
   */
  const login = (livreurData) => {
    setLivreur(livreurData);
    setIsAuthenticated(true);
    localStorage.setItem('livreur', JSON.stringify(livreurData));
  };

  /**
   * Déconnecte le livreur
   */
  const logout = () => {
    setLivreur(null);
    setIsAuthenticated(false);
    localStorage.removeItem('livreur');
  };

  /**
   * Met à jour les données du livreur
   */
  const updateLivreur = (updatedData) => {
    const newLivreurData = { ...livreur, ...updatedData };
    setLivreur(newLivreurData);
    localStorage.setItem('livreur', JSON.stringify(newLivreurData));
  };

  const value = {
    livreur,
    isAuthenticated,
    login,
    logout,
    updateLivreur,
  };

  return (
    <LivreurContext.Provider value={value}>
      {children}
    </LivreurContext.Provider>
  );
};