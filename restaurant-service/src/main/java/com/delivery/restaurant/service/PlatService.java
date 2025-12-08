package com.delivery.restaurant.service;

import com.delivery.restaurant.dto.CreatePlatRequest;
import com.delivery.restaurant.dto.PlatDTO;
import com.delivery.restaurant.dto.UpdatePlatRequest;

import java.math.BigDecimal;
import java.util.List;

/**
 * Interface du service Plat
 */
public interface PlatService {

    /**
     * Récupère tous les plats
     */
    List<PlatDTO> getAllPlats();

    /**
     * Récupère un plat par son ID
     */
    PlatDTO getPlatById(Long id);

    /**
     * Crée un nouveau plat
     */
    PlatDTO createPlat(CreatePlatRequest request);

    /**
     * Met à jour un plat
     */
    PlatDTO updatePlat(Long id, UpdatePlatRequest request);

    /**
     * Supprime un plat
     */
    void deletePlat(Long id);

    /**
     * Récupère tous les plats d'un restaurant
     */
    List<PlatDTO> getPlatsByRestaurant(Long restaurantId);

    /**
     * Récupère les plats disponibles d'un restaurant
     */
    List<PlatDTO> getAvailablePlatsByRestaurant(Long restaurantId);

    /**
     * Recherche par nom
     */
    List<PlatDTO> searchByName(String nom);

    /**
     * Recherche par catégorie
     */
    List<PlatDTO> searchByCategorie(String categorie);

    /**
     * Recherche par fourchette de prix
     */
    List<PlatDTO> searchByPriceRange(BigDecimal prixMin, BigDecimal prixMax);

    /**
     * Recherche avancée
     */
    List<PlatDTO> advancedSearch(Long restaurantId, String nom, String categorie,
                                 BigDecimal prixMax, Boolean disponible);
}