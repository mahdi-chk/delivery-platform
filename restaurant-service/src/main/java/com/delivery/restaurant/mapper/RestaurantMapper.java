package com.delivery.restaurant.mapper;

import com.delivery.restaurant.dto.CreateRestaurantRequest;
import com.delivery.restaurant.dto.RestaurantDTO;
import com.delivery.restaurant.dto.UpdateRestaurantRequest;
import com.delivery.restaurant.model.Restaurant;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

/**
 * Mapper pour convertir entre Restaurant et ses DTOs
 */
@Component
public class RestaurantMapper {

    private final PlatMapper platMapper;

    public RestaurantMapper(PlatMapper platMapper) {
        this.platMapper = platMapper;
    }

    /**
     * Convertit une entité Restaurant en DTO
     */
    public RestaurantDTO toDTO(Restaurant restaurant) {
        if (restaurant == null) {
            return null;
        }

        RestaurantDTO dto = new RestaurantDTO();
        dto.setId(restaurant.getId());
        dto.setNom(restaurant.getNom());
        dto.setAdresse(restaurant.getAdresse());
        dto.setTelephone(restaurant.getTelephone());
        dto.setTypesCuisine(restaurant.getTypesCuisine());
        dto.setHorairesOuverture(restaurant.getHorairesOuverture());
        dto.setDisponible(restaurant.getDisponible());
        dto.setRating(restaurant.getRating());
        dto.setNombrePlats(restaurant.getPlats() != null ? restaurant.getPlats().size() : 0);
        dto.setCreatedAt(restaurant.getCreatedAt());
        dto.setUpdatedAt(restaurant.getUpdatedAt());

        // Mapper les plats si nécessaire
        if (restaurant.getPlats() != null && !restaurant.getPlats().isEmpty()) {
            dto.setPlats(restaurant.getPlats().stream()
                    .map(platMapper::toDTO)
                    .collect(Collectors.toList()));
        }

        return dto;
    }

    /**
     * Convertit un CreateRestaurantRequest en entité Restaurant
     */
    public Restaurant toEntity(CreateRestaurantRequest request) {
        if (request == null) {
            return null;
        }

        Restaurant restaurant = new Restaurant();
        restaurant.setNom(request.getNom());
        restaurant.setAdresse(request.getAdresse());
        restaurant.setTelephone(request.getTelephone());
        restaurant.setTypesCuisine(request.getTypesCuisine());
        restaurant.setHorairesOuverture(request.getHorairesOuverture());
        restaurant.setDisponible(request.getDisponible() != null ? request.getDisponible() : true);
        restaurant.setRating(request.getRating() != null ? request.getRating() : 0.0);

        return restaurant;
    }

    /**
     * Met à jour une entité Restaurant à partir d'un UpdateRestaurantRequest
     */
    public void updateEntityFromDTO(UpdateRestaurantRequest request, Restaurant restaurant) {
        if (request == null || restaurant == null) {
            return;
        }

        if (request.getNom() != null) {
            restaurant.setNom(request.getNom());
        }
        if (request.getAdresse() != null) {
            restaurant.setAdresse(request.getAdresse());
        }
        if (request.getTelephone() != null) {
            restaurant.setTelephone(request.getTelephone());
        }
        if (request.getTypesCuisine() != null) {
            restaurant.setTypesCuisine(request.getTypesCuisine());
        }
        if (request.getHorairesOuverture() != null) {
            restaurant.setHorairesOuverture(request.getHorairesOuverture());
        }
        if (request.getDisponible() != null) {
            restaurant.setDisponible(request.getDisponible());
        }
        if (request.getRating() != null) {
            restaurant.setRating(request.getRating());
        }
    }
}