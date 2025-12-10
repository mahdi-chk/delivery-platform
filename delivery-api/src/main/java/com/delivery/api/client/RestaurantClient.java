package com.delivery.api.client;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Collections;
import java.util.List;

/**
 * Client Feign pour Restaurant Service
 */
@FeignClient(name = "restaurant-service")
public interface RestaurantClient {

    @GetMapping("/api/restaurants")
    @CircuitBreaker(name = "restaurantService", fallbackMethod = "getAllRestaurantsFallback")
    List<RestaurantDTO> getAllRestaurants();

    @GetMapping("/api/restaurants/{id}")
    @CircuitBreaker(name = "restaurantService", fallbackMethod = "getRestaurantFallback")
    RestaurantDTO getRestaurant(@PathVariable("id") Long id);

    @GetMapping("/api/restaurants/{id}/plats")
    @CircuitBreaker(name = "restaurantService", fallbackMethod = "getRestaurantWithPlatsFallback")
    RestaurantDTO getRestaurantWithPlats(@PathVariable("id") Long id);

    @GetMapping("/api/plats/{id}")
    @CircuitBreaker(name = "restaurantService", fallbackMethod = "getPlatFallback")
    PlatDTO getPlat(@PathVariable("id") Long id);

    // Fallback methods
    default List<RestaurantDTO> getAllRestaurantsFallback(Exception ex) {
        return Collections.emptyList();
    }

    default RestaurantDTO getRestaurantFallback(Long id, Exception ex) {
        RestaurantDTO fallback = new RestaurantDTO();
        fallback.setId(id);
        fallback.setNom("Service temporairement indisponible");
        return fallback;
    }

    default RestaurantDTO getRestaurantWithPlatsFallback(Long id, Exception ex) {
        return getRestaurantFallback(id, ex);
    }

    default PlatDTO getPlatFallback(Long id, Exception ex) {
        PlatDTO fallback = new PlatDTO();
        fallback.setId(id);
        fallback.setNom("Plat temporairement indisponible");
        return fallback;
    }
}