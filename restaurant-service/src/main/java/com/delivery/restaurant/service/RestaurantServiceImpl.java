package com.delivery.restaurant.service;

import com.delivery.restaurant.dto.CreateRestaurantRequest;
import com.delivery.restaurant.dto.RestaurantDTO;
import com.delivery.restaurant.dto.UpdateRestaurantRequest;
import com.delivery.restaurant.exception.BadRequestException;
import com.delivery.restaurant.exception.ResourceNotFoundException;
import com.delivery.restaurant.mapper.RestaurantMapper;
import com.delivery.restaurant.model.Restaurant;
import com.delivery.restaurant.repository.RestaurantRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Implémentation du service Restaurant
 */
@Service
@Transactional
public class RestaurantServiceImpl implements RestaurantService {

    private static final Logger logger = LoggerFactory.getLogger(RestaurantServiceImpl.class);

    private final RestaurantRepository restaurantRepository;
    private final RestaurantMapper restaurantMapper;

    public RestaurantServiceImpl(RestaurantRepository restaurantRepository,
                                 RestaurantMapper restaurantMapper) {
        this.restaurantRepository = restaurantRepository;
        this.restaurantMapper = restaurantMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<RestaurantDTO> getAllRestaurants() {
        logger.info("Fetching all restaurants");
        List<Restaurant> restaurants = restaurantRepository.findAll();
        return restaurants.stream()
                .map(restaurantMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public RestaurantDTO getRestaurantById(Long id) {
        logger.info("Fetching restaurant with id: {}", id);
        Restaurant restaurant = restaurantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant", "id", id));
        return restaurantMapper.toDTO(restaurant);
    }

    @Override
    public RestaurantDTO createRestaurant(CreateRestaurantRequest request) {
        logger.info("Creating new restaurant: {}", request.getNom());

        // Vérifier si un restaurant avec le même nom existe déjà
        if (restaurantRepository.existsByNomIgnoreCase(request.getNom())) {
            throw new BadRequestException("Un restaurant avec le nom '" + request.getNom() + "' existe déjà");
        }

        Restaurant restaurant = restaurantMapper.toEntity(request);
        Restaurant savedRestaurant = restaurantRepository.save(restaurant);

        logger.info("Restaurant created successfully with id: {}", savedRestaurant.getId());
        return restaurantMapper.toDTO(savedRestaurant);
    }

    @Override
    public RestaurantDTO updateRestaurant(Long id, UpdateRestaurantRequest request) {
        logger.info("Updating restaurant with id: {}", id);

        Restaurant restaurant = restaurantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant", "id", id));

        // Vérifier si le nouveau nom existe déjà (si le nom est modifié)
        if (request.getNom() != null && !request.getNom().equalsIgnoreCase(restaurant.getNom())) {
            if (restaurantRepository.existsByNomIgnoreCase(request.getNom())) {
                throw new BadRequestException("Un restaurant avec le nom '" + request.getNom() + "' existe déjà");
            }
        }

        restaurantMapper.updateEntityFromDTO(request, restaurant);
        Restaurant updatedRestaurant = restaurantRepository.save(restaurant);

        logger.info("Restaurant updated successfully with id: {}", id);
        return restaurantMapper.toDTO(updatedRestaurant);
    }

    @Override
    public void deleteRestaurant(Long id) {
        logger.info("Deleting restaurant with id: {}", id);

        Restaurant restaurant = restaurantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant", "id", id));

        restaurantRepository.delete(restaurant);
        logger.info("Restaurant deleted successfully with id: {}", id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RestaurantDTO> getAvailableRestaurants() {
        logger.info("Fetching available restaurants");
        List<Restaurant> restaurants = restaurantRepository.findByDisponibleTrue();
        return restaurants.stream()
                .map(restaurantMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<RestaurantDTO> searchByName(String nom) {
        logger.info("Searching restaurants by name: {}", nom);
        List<Restaurant> restaurants = restaurantRepository.findByNomContainingIgnoreCase(nom);
        return restaurants.stream()
                .map(restaurantMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<RestaurantDTO> searchByTypeCuisine(String typeCuisine) {
        logger.info("Searching restaurants by type cuisine: {}", typeCuisine);
        List<Restaurant> restaurants = restaurantRepository
                .findByTypesCuisineContainingIgnoreCase(typeCuisine);
        return restaurants.stream()
                .map(restaurantMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<RestaurantDTO> searchByMinimumRating(Double rating) {
        logger.info("Searching restaurants with minimum rating: {}", rating);
        List<Restaurant> restaurants = restaurantRepository.findByRatingGreaterThanEqual(rating);
        return restaurants.stream()
                .map(restaurantMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<RestaurantDTO> advancedSearch(String nom, String typeCuisine, Boolean disponible) {
        logger.info("Advanced search - nom: {}, typeCuisine: {}, disponible: {}",
                nom, typeCuisine, disponible);
        List<Restaurant> restaurants = restaurantRepository
                .rechercheAvancee(nom, typeCuisine, disponible);
        return restaurants.stream()
                .map(restaurantMapper::toDTO)
                .collect(Collectors.toList());
    }
}