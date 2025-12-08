package com.delivery.restaurant.service;

import com.delivery.restaurant.dto.CreatePlatRequest;
import com.delivery.restaurant.dto.PlatDTO;
import com.delivery.restaurant.dto.UpdatePlatRequest;
import com.delivery.restaurant.exception.ResourceNotFoundException;
import com.delivery.restaurant.mapper.PlatMapper;
import com.delivery.restaurant.model.Plat;
import com.delivery.restaurant.model.Restaurant;
import com.delivery.restaurant.repository.PlatRepository;
import com.delivery.restaurant.repository.RestaurantRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Implémentation du service Plat
 */
@Service
@Transactional
public class PlatServiceImpl implements PlatService {

    private static final Logger logger = LoggerFactory.getLogger(PlatServiceImpl.class);

    private final PlatRepository platRepository;
    private final RestaurantRepository restaurantRepository;
    private final PlatMapper platMapper;

    public PlatServiceImpl(PlatRepository platRepository,
                           RestaurantRepository restaurantRepository,
                           PlatMapper platMapper) {
        this.platRepository = platRepository;
        this.restaurantRepository = restaurantRepository;
        this.platMapper = platMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<PlatDTO> getAllPlats() {
        logger.info("Fetching all plats");
        List<Plat> plats = platRepository.findAll();
        return plats.stream()
                .map(platMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public PlatDTO getPlatById(Long id) {
        logger.info("Fetching plat with id: {}", id);
        Plat plat = platRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Plat", "id", id));
        return platMapper.toDTO(plat);
    }

    @Override
    public PlatDTO createPlat(CreatePlatRequest request) {
        logger.info("Creating new plat: {} for restaurant id: {}",
                request.getNom(), request.getRestaurantId());

        // Vérifier que le restaurant existe
        Restaurant restaurant = restaurantRepository.findById(request.getRestaurantId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Restaurant", "id", request.getRestaurantId()));

        Plat plat = platMapper.toEntity(request);
        plat.setRestaurant(restaurant);

        Plat savedPlat = platRepository.save(plat);
        logger.info("Plat created successfully with id: {}", savedPlat.getId());

        return platMapper.toDTO(savedPlat);
    }

    @Override
    public PlatDTO updatePlat(Long id, UpdatePlatRequest request) {
        logger.info("Updating plat with id: {}", id);

        Plat plat = platRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Plat", "id", id));

        platMapper.updateEntityFromDTO(request, plat);
        Plat updatedPlat = platRepository.save(plat);

        logger.info("Plat updated successfully with id: {}", id);
        return platMapper.toDTO(updatedPlat);
    }

    @Override
    public void deletePlat(Long id) {
        logger.info("Deleting plat with id: {}", id);

        Plat plat = platRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Plat", "id", id));

        platRepository.delete(plat);
        logger.info("Plat deleted successfully with id: {}", id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PlatDTO> getPlatsByRestaurant(Long restaurantId) {
        logger.info("Fetching plats for restaurant id: {}", restaurantId);

        // Vérifier que le restaurant existe
        if (!restaurantRepository.existsById(restaurantId)) {
            throw new ResourceNotFoundException("Restaurant", "id", restaurantId);
        }

        List<Plat> plats = platRepository.findByRestaurantId(restaurantId);
        return plats.stream()
                .map(platMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<PlatDTO> getAvailablePlatsByRestaurant(Long restaurantId) {
        logger.info("Fetching available plats for restaurant id: {}", restaurantId);

        // Vérifier que le restaurant existe
        if (!restaurantRepository.existsById(restaurantId)) {
            throw new ResourceNotFoundException("Restaurant", "id", restaurantId);
        }

        List<Plat> plats = platRepository.findByRestaurantIdAndDisponibleTrue(restaurantId);
        return plats.stream()
                .map(platMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<PlatDTO> searchByName(String nom) {
        logger.info("Searching plats by name: {}", nom);
        List<Plat> plats = platRepository.findByNomContainingIgnoreCase(nom);
        return plats.stream()
                .map(platMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<PlatDTO> searchByCategorie(String categorie) {
        logger.info("Searching plats by categorie: {}", categorie);
        List<Plat> plats = platRepository.findByCategorieIgnoreCase(categorie);
        return plats.stream()
                .map(platMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<PlatDTO> searchByPriceRange(BigDecimal prixMin, BigDecimal prixMax) {
        logger.info("Searching plats with price range: {} - {}", prixMin, prixMax);
        List<Plat> plats = platRepository.findByPrixBetween(prixMin, prixMax);
        return plats.stream()
                .map(platMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<PlatDTO> advancedSearch(Long restaurantId, String nom, String categorie,
                                        BigDecimal prixMax, Boolean disponible) {
        logger.info("Advanced search - restaurantId: {}, nom: {}, categorie: {}, prixMax: {}, disponible: {}",
                restaurantId, nom, categorie, prixMax, disponible);
        List<Plat> plats = platRepository.rechercheAvancee(
                restaurantId, nom, categorie, prixMax, disponible);
        return plats.stream()
                .map(platMapper::toDTO)
                .collect(Collectors.toList());
    }
}