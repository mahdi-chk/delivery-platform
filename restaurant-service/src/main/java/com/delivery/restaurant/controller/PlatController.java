package com.delivery.restaurant.controller;

import com.delivery.restaurant.dto.CreatePlatRequest;
import com.delivery.restaurant.dto.PlatDTO;
import com.delivery.restaurant.dto.UpdatePlatRequest;
import com.delivery.restaurant.service.PlatService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controller REST pour la gestion des plats
 */
@RestController
@RequestMapping("/api/plats")
@CrossOrigin(origins = "*")
public class PlatController {

    private static final Logger logger = LoggerFactory.getLogger(PlatController.class);

    private final PlatService platService;

    public PlatController(PlatService platService) {
        this.platService = platService;
    }

    /**
     * GET /api/plats
     * Récupère tous les plats
     */
    @GetMapping
    public ResponseEntity<List<PlatDTO>> getAllPlats() {
        logger.info("GET /api/plats - Fetching all plats");
        List<PlatDTO> plats = platService.getAllPlats();
        return ResponseEntity.ok(plats);
    }

    /**
     * GET /api/plats/{id}
     * Récupère un plat par son ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<PlatDTO> getPlatById(@PathVariable Long id) {
        logger.info("GET /api/plats/{} - Fetching plat by id", id);
        PlatDTO plat = platService.getPlatById(id);
        return ResponseEntity.ok(plat);
    }

    /**
     * POST /api/plats
     * Crée un nouveau plat
     */
    @PostMapping
    public ResponseEntity<PlatDTO> createPlat(@Valid @RequestBody CreatePlatRequest request) {
        logger.info("POST /api/plats - Creating new plat: {} for restaurant: {}",
                request.getNom(), request.getRestaurantId());
        PlatDTO createdPlat = platService.createPlat(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdPlat);
    }

    /**
     * PUT /api/plats/{id}
     * Met à jour un plat
     */
    @PutMapping("/{id}")
    public ResponseEntity<PlatDTO> updatePlat(
            @PathVariable Long id,
            @Valid @RequestBody UpdatePlatRequest request) {
        logger.info("PUT /api/plats/{} - Updating plat", id);
        PlatDTO updatedPlat = platService.updatePlat(id, request);
        return ResponseEntity.ok(updatedPlat);
    }

    /**
     * DELETE /api/plats/{id}
     * Supprime un plat
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deletePlat(@PathVariable Long id) {
        logger.info("DELETE /api/plats/{} - Deleting plat", id);
        platService.deletePlat(id);

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Plat supprimé avec succès");
        response.put("id", id);

        return ResponseEntity.ok(response);
    }

    /**
     * GET /api/plats/restaurant/{restaurantId}
     * Récupère tous les plats d'un restaurant
     */
    @GetMapping("/restaurant/{restaurantId}")
    public ResponseEntity<List<PlatDTO>> getPlatsByRestaurant(@PathVariable Long restaurantId) {
        logger.info("GET /api/plats/restaurant/{} - Fetching plats by restaurant", restaurantId);
        List<PlatDTO> plats = platService.getPlatsByRestaurant(restaurantId);
        return ResponseEntity.ok(plats);
    }

    /**
     * GET /api/plats/restaurant/{restaurantId}/disponibles
     * Récupère les plats disponibles d'un restaurant
     */
    @GetMapping("/restaurant/{restaurantId}/disponibles")
    public ResponseEntity<List<PlatDTO>> getAvailablePlatsByRestaurant(
            @PathVariable Long restaurantId) {
        logger.info("GET /api/plats/restaurant/{}/disponibles - Fetching available plats",
                restaurantId);
        List<PlatDTO> plats = platService.getAvailablePlatsByRestaurant(restaurantId);
        return ResponseEntity.ok(plats);
    }

    /**
     * GET /api/plats/search/nom?q={nom}
     * Recherche par nom
     */
    @GetMapping("/search/nom")
    public ResponseEntity<List<PlatDTO>> searchByName(@RequestParam("q") String nom) {
        logger.info("GET /api/plats/search/nom?q={} - Searching by name", nom);
        List<PlatDTO> plats = platService.searchByName(nom);
        return ResponseEntity.ok(plats);
    }

    /**
     * GET /api/plats/search/categorie?cat={categorie}
     * Recherche par catégorie
     */
    @GetMapping("/search/categorie")
    public ResponseEntity<List<PlatDTO>> searchByCategorie(
            @RequestParam("cat") String categorie) {
        logger.info("GET /api/plats/search/categorie?cat={} - Searching by category", categorie);
        List<PlatDTO> plats = platService.searchByCategorie(categorie);
        return ResponseEntity.ok(plats);
    }

    /**
     * GET /api/plats/search/prix?min={min}&max={max}
     * Recherche par fourchette de prix
     */
    @GetMapping("/search/prix")
    public ResponseEntity<List<PlatDTO>> searchByPriceRange(
            @RequestParam("min") BigDecimal prixMin,
            @RequestParam("max") BigDecimal prixMax) {
        logger.info("GET /api/plats/search/prix?min={}&max={} - Searching by price range",
                prixMin, prixMax);
        List<PlatDTO> plats = platService.searchByPriceRange(prixMin, prixMax);
        return ResponseEntity.ok(plats);
    }

    /**
     * GET /api/plats/search/advanced
     * Recherche avancée avec plusieurs critères
     * Paramètres optionnels: restaurantId, nom, categorie, prixMax, disponible
     */
    @GetMapping("/search/advanced")
    public ResponseEntity<List<PlatDTO>> advancedSearch(
            @RequestParam(required = false) Long restaurantId,
            @RequestParam(required = false) String nom,
            @RequestParam(required = false) String categorie,
            @RequestParam(required = false) BigDecimal prixMax,
            @RequestParam(required = false) Boolean disponible) {
        logger.info("GET /api/plats/search/advanced - Advanced search with restaurantId: {}, " +
                        "nom: {}, categorie: {}, prixMax: {}, disponible: {}",
                restaurantId, nom, categorie, prixMax, disponible);
        List<PlatDTO> plats = platService.advancedSearch(
                restaurantId, nom, categorie, prixMax, disponible);
        return ResponseEntity.ok(plats);
    }
}