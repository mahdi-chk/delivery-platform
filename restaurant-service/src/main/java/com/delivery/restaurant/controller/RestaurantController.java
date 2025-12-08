package com.delivery.restaurant.controller;

import com.delivery.restaurant.dto.CreateRestaurantRequest;
import com.delivery.restaurant.dto.RestaurantDTO;
import com.delivery.restaurant.dto.UpdateRestaurantRequest;
import com.delivery.restaurant.service.RestaurantService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controller REST pour la gestion des restaurants
 */
@RestController
@RequestMapping("/api/restaurants")
@CrossOrigin(origins = "*")
public class RestaurantController {

    private static final Logger logger = LoggerFactory.getLogger(RestaurantController.class);

    private final RestaurantService restaurantService;

    public RestaurantController(RestaurantService restaurantService) {
        this.restaurantService = restaurantService;
    }

    /**
     * GET /api/restaurants
     * Récupère tous les restaurants
     */
    @GetMapping
    public ResponseEntity<List<RestaurantDTO>> getAllRestaurants() {
        logger.info("GET /api/restaurants - Fetching all restaurants");
        List<RestaurantDTO> restaurants = restaurantService.getAllRestaurants();
        return ResponseEntity.ok(restaurants);
    }

    /**
     * GET /api/restaurants/{id}
     * Récupère un restaurant par son ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<RestaurantDTO> getRestaurantById(@PathVariable Long id) {
        logger.info("GET /api/restaurants/{} - Fetching restaurant by id", id);
        RestaurantDTO restaurant = restaurantService.getRestaurantById(id);
        return ResponseEntity.ok(restaurant);
    }

    /**
     * POST /api/restaurants
     * Crée un nouveau restaurant
     */
    @PostMapping
    public ResponseEntity<RestaurantDTO> createRestaurant(
            @Valid @RequestBody CreateRestaurantRequest request) {
        logger.info("POST /api/restaurants - Creating new restaurant: {}", request.getNom());
        RestaurantDTO createdRestaurant = restaurantService.createRestaurant(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdRestaurant);
    }

    /**
     * PUT /api/restaurants/{id}
     * Met à jour un restaurant
     */
    @PutMapping("/{id}")
    public ResponseEntity<RestaurantDTO> updateRestaurant(
            @PathVariable Long id,
            @Valid @RequestBody UpdateRestaurantRequest request) {
        logger.info("PUT /api/restaurants/{} - Updating restaurant", id);
        RestaurantDTO updatedRestaurant = restaurantService.updateRestaurant(id, request);
        return ResponseEntity.ok(updatedRestaurant);
    }

    /**
     * DELETE /api/restaurants/{id}
     * Supprime un restaurant
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteRestaurant(@PathVariable Long id) {
        logger.info("DELETE /api/restaurants/{} - Deleting restaurant", id);
        restaurantService.deleteRestaurant(id);

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Restaurant supprimé avec succès");
        response.put("id", id);

        return ResponseEntity.ok(response);
    }

    /**
     * GET /api/restaurants/disponibles
     * Récupère les restaurants disponibles
     */
    @GetMapping("/disponibles")
    public ResponseEntity<List<RestaurantDTO>> getAvailableRestaurants() {
        logger.info("GET /api/restaurants/disponibles - Fetching available restaurants");
        List<RestaurantDTO> restaurants = restaurantService.getAvailableRestaurants();
        return ResponseEntity.ok(restaurants);
    }

    /**
     * GET /api/restaurants/search/nom?q={nom}
     * Recherche par nom
     */
    @GetMapping("/search/nom")
    public ResponseEntity<List<RestaurantDTO>> searchByName(@RequestParam("q") String nom) {
        logger.info("GET /api/restaurants/search/nom?q={} - Searching by name", nom);
        List<RestaurantDTO> restaurants = restaurantService.searchByName(nom);
        return ResponseEntity.ok(restaurants);
    }

    /**
     * GET /api/restaurants/search/cuisine?type={type}
     * Recherche par type de cuisine
     */
    @GetMapping("/search/cuisine")
    public ResponseEntity<List<RestaurantDTO>> searchByTypeCuisine(
            @RequestParam("type") String typeCuisine) {
        logger.info("GET /api/restaurants/search/cuisine?type={} - Searching by cuisine type",
                typeCuisine);
        List<RestaurantDTO> restaurants = restaurantService.searchByTypeCuisine(typeCuisine);
        return ResponseEntity.ok(restaurants);
    }

    /**
     * GET /api/restaurants/search/rating?min={rating}
     * Recherche par rating minimum
     */
    @GetMapping("/search/rating")
    public ResponseEntity<List<RestaurantDTO>> searchByMinimumRating(
            @RequestParam("min") Double rating) {
        logger.info("GET /api/restaurants/search/rating?min={} - Searching by minimum rating",
                rating);
        List<RestaurantDTO> restaurants = restaurantService.searchByMinimumRating(rating);
        return ResponseEntity.ok(restaurants);
    }

    /**
     * GET /api/restaurants/search/advanced
     * Recherche avancée avec plusieurs critères
     * Paramètres optionnels: nom, typeCuisine, disponible
     */
    @GetMapping("/search/advanced")
    public ResponseEntity<List<RestaurantDTO>> advancedSearch(
            @RequestParam(required = false) String nom,
            @RequestParam(required = false) String typeCuisine,
            @RequestParam(required = false) Boolean disponible) {
        logger.info("GET /api/restaurants/search/advanced - Advanced search with nom: {}, " +
                "typeCuisine: {}, disponible: {}", nom, typeCuisine, disponible);
        List<RestaurantDTO> restaurants = restaurantService.advancedSearch(
                nom, typeCuisine, disponible);
        return ResponseEntity.ok(restaurants);
    }

    /**
     * GET /api/restaurants/{id}/plats
     * Récupère tous les plats d'un restaurant
     * (Délégué au PlatController mais accessible ici aussi pour commodité)
     */
    @GetMapping("/{id}/plats")
    public ResponseEntity<Map<String, Object>> getRestaurantWithPlats(@PathVariable Long id) {
        logger.info("GET /api/restaurants/{}/plats - Fetching restaurant with its plats", id);
        RestaurantDTO restaurant = restaurantService.getRestaurantById(id);

        Map<String, Object> response = new HashMap<>();
        response.put("restaurant", restaurant);
        response.put("nombrePlats", restaurant.getNombrePlats());
        response.put("plats", restaurant.getPlats());

        return ResponseEntity.ok(response);
    }
}