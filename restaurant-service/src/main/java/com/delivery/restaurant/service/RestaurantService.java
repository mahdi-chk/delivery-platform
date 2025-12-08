package com.delivery.restaurant.service;

import com.delivery.restaurant.dto.CreateRestaurantRequest;
import com.delivery.restaurant.dto.RestaurantDTO;
import com.delivery.restaurant.dto.UpdateRestaurantRequest;

import java.util.List;

/**
 * Interface du service Restaurant
 */
public interface RestaurantService {

    /**
     * Récupère tous les restaurants
     */
    List<RestaurantDTO> getAllRestaurants();

    /**
     * Récupère un restaurant par son ID
     */
    RestaurantDTO getRestaurantById(Long id);

    /**
     * Crée un nouveau restaurant
     */
    RestaurantDTO createRestaurant(CreateRestaurantRequest request);

    /**
     * Met à jour un restaurant
     */
    RestaurantDTO updateRestaurant(Long id, UpdateRestaurantRequest request);

    /**
     * Supprime un restaurant
     */
    void deleteRestaurant(Long id);

    /**
     * Récupère les restaurants disponibles
     */
    List<RestaurantDTO> getAvailableRestaurants();

    /**
     * Recherche par nom
     */
    List<RestaurantDTO> searchByName(String nom);

    /**
     * Recherche par type de cuisine
     */
    List<RestaurantDTO> searchByTypeCuisine(String typeCuisine);

    /**
     * Recherche par rating minimum
     */
    List<RestaurantDTO> searchByMinimumRating(Double rating);

    /**
     * Recherche avancée
     */
    List<RestaurantDTO> advancedSearch(String nom, String typeCuisine, Boolean disponible);
}