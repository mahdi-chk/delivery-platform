package com.delivery.commande.client;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * Client Feign pour communiquer avec Restaurant Service
 *
 * Circuit Breaker activé pour la résilience
 */
@FeignClient(name = "restaurant-service")
public interface RestaurantClient {

    /**
     * Récupère un restaurant par son ID
     */
    @GetMapping("/api/restaurants/{id}")
    @CircuitBreaker(name = "restaurantService", fallbackMethod = "getRestaurantFallback")
    RestaurantDTO getRestaurant(@PathVariable("id") Long id);

    /**
     * Récupère un plat par son ID
     */
    @GetMapping("/api/plats/{id}")
    @CircuitBreaker(name = "restaurantService", fallbackMethod = "getPlatFallback")
    PlatDTO getPlat(@PathVariable("id") Long id);

    /**
     * Méthode de fallback pour getRestaurant
     */
    default RestaurantDTO getRestaurantFallback(Long id, Exception ex) {
        RestaurantDTO fallback = new RestaurantDTO();
        fallback.setId(id);
        fallback.setNom("Restaurant temporairement indisponible");
        fallback.setDisponible(false);
        return fallback;
    }

    /**
     * Méthode de fallback pour getPlat
     */
    default PlatDTO getPlatFallback(Long id, Exception ex) {
        PlatDTO fallback = new PlatDTO();
        fallback.setId(id);
        fallback.setNom("Plat temporairement indisponible");
        fallback.setDisponible(false);
        return fallback;
    }
}