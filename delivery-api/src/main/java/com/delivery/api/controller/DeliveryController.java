package com.delivery.api.controller;

import com.delivery.api.client.RestaurantDTO;
import com.delivery.api.dto.CommandeCompleteDTO;
import com.delivery.api.dto.CreateCommandeCompletRequest;
import com.delivery.api.dto.RestaurantMenuDTO;
import com.delivery.api.dto.SuiviCommandeDTO;
import com.delivery.api.service.DeliveryOrchestrationService;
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
 * Controller REST pour l'API d'agrégation Delivery
 */
@RestController
@RequestMapping("/api/delivery")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:4200"})
public class DeliveryController {

    private static final Logger logger = LoggerFactory.getLogger(DeliveryController.class);

    private final DeliveryOrchestrationService orchestrationService;

    public DeliveryController(DeliveryOrchestrationService orchestrationService) {
        this.orchestrationService = orchestrationService;
    }

    /**
     * GET /api/delivery/restaurants
     * Récupère tous les restaurants disponibles
     */
    @GetMapping("/restaurants")
    public ResponseEntity<Map<String, Object>> getAllRestaurants() {
        logger.info("GET /api/delivery/restaurants - Fetching available restaurants");

        List<RestaurantDTO> restaurants = orchestrationService.getAllRestaurantsDisponibles();

        Map<String, Object> response = new HashMap<>();
        response.put("restaurants", restaurants);
        response.put("total", restaurants.size());
        response.put("success", true);

        return ResponseEntity.ok(response);
    }

    /**
     * GET /api/delivery/restaurants/{id}/menu
     * Récupère un restaurant avec son menu organisé
     */
    @GetMapping("/restaurants/{id}/menu")
    public ResponseEntity<RestaurantMenuDTO> getRestaurantMenu(@PathVariable Long id) {
        logger.info("GET /api/delivery/restaurants/{}/menu - Fetching restaurant menu", id);

        RestaurantMenuDTO menu = orchestrationService.getRestaurantAvecMenu(id);
        return ResponseEntity.ok(menu);
    }

    /**
     * POST /api/delivery/commandes
     * Crée une commande complète
     */
    @PostMapping("/commandes")
    public ResponseEntity<CommandeCompleteDTO> creerCommande(
            @Valid @RequestBody CreateCommandeCompletRequest request) {
        logger.info("POST /api/delivery/commandes - Creating order for: {}", request.getClientNom());

        CommandeCompleteDTO commande = orchestrationService.creerCommandeComplete(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(commande);
    }

    /**
     * GET /api/delivery/commandes/{id}/suivi
     * Récupère le suivi d'une commande
     */
    @GetMapping("/commandes/{id}/suivi")
    public ResponseEntity<SuiviCommandeDTO> getSuiviCommande(@PathVariable Long id) {
        logger.info("GET /api/delivery/commandes/{}/suivi - Fetching order tracking", id);

        SuiviCommandeDTO suivi = orchestrationService.getSuiviCommande(id);
        return ResponseEntity.ok(suivi);
    }

    /**
     * GET /api/delivery/commandes/historique
     * Récupère l'historique des commandes d'un client
     */
    @GetMapping("/commandes/historique")
    public ResponseEntity<Map<String, Object>> getHistoriqueCommandes(
            @RequestParam String clientNom) {
        logger.info("GET /api/delivery/commandes/historique?clientNom={}", clientNom);

        List<CommandeCompleteDTO> commandes = orchestrationService.getHistoriqueClient(clientNom);

        Map<String, Object> response = new HashMap<>();
        response.put("commandes", commandes);
        response.put("total", commandes.size());
        response.put("clientNom", clientNom);

        return ResponseEntity.ok(response);
    }

    /**
     * GET /api/delivery/health
     * Health check de l'API
     */
    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> healthCheck() {
        Map<String, Object> health = new HashMap<>();
        health.put("status", "UP");
        health.put("service", "Delivery API");
        health.put("timestamp", System.currentTimeMillis());

        return ResponseEntity.ok(health);
    }
}