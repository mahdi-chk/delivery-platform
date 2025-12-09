package com.delivery.commande.controller;

import com.delivery.commande.dto.CommandeDTO;
import com.delivery.commande.dto.CreateCommandeRequest;
import com.delivery.commande.dto.UpdateCommandeRequest;
import com.delivery.commande.model.StatutCommande;
import com.delivery.commande.service.CommandeService;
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
 * Controller REST pour la gestion des commandes
 */
@RestController
@RequestMapping("/api/commandes")
@CrossOrigin(origins = "*")
public class CommandeController {

    private static final Logger logger = LoggerFactory.getLogger(CommandeController.class);

    private final CommandeService commandeService;

    public CommandeController(CommandeService commandeService) {
        this.commandeService = commandeService;
    }

    /**
     * GET /api/commandes
     * Récupère toutes les commandes
     */
    @GetMapping
    public ResponseEntity<List<CommandeDTO>> getAllCommandes() {
        logger.info("GET /api/commandes - Fetching all commandes");
        List<CommandeDTO> commandes = commandeService.getAllCommandes();
        return ResponseEntity.ok(commandes);
    }

    /**
     * GET /api/commandes/{id}
     * Récupère une commande par son ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<CommandeDTO> getCommandeById(@PathVariable Long id) {
        logger.info("GET /api/commandes/{} - Fetching commande by id", id);
        CommandeDTO commande = commandeService.getCommandeById(id);
        return ResponseEntity.ok(commande);
    }

    /**
     * POST /api/commandes
     * Crée une nouvelle commande
     */
    @PostMapping
    public ResponseEntity<CommandeDTO> createCommande(
            @Valid @RequestBody CreateCommandeRequest request) {
        logger.info("POST /api/commandes - Creating new commande for client: {}",
                request.getClientNom());
        CommandeDTO createdCommande = commandeService.createCommande(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdCommande);
    }

    /**
     * PUT /api/commandes/{id}
     * Met à jour une commande
     */
    @PutMapping("/{id}")
    public ResponseEntity<CommandeDTO> updateCommande(
            @PathVariable Long id,
            @Valid @RequestBody UpdateCommandeRequest request) {
        logger.info("PUT /api/commandes/{} - Updating commande", id);
        CommandeDTO updatedCommande = commandeService.updateCommande(id, request);
        return ResponseEntity.ok(updatedCommande);
    }

    /**
     * DELETE /api/commandes/{id}
     * Supprime une commande
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteCommande(@PathVariable Long id) {
        logger.info("DELETE /api/commandes/{} - Deleting commande", id);
        commandeService.deleteCommande(id);

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Commande supprimée avec succès");
        response.put("id", id);

        return ResponseEntity.ok(response);
    }

    /**
     * GET /api/commandes/client/{nom}
     * Récupère les commandes d'un client
     */
    @GetMapping("/client/{nom}")
    public ResponseEntity<List<CommandeDTO>> getCommandesByClient(@PathVariable String nom) {
        logger.info("GET /api/commandes/client/{} - Fetching commandes by client", nom);
        List<CommandeDTO> commandes = commandeService.getCommandesByClient(nom);
        return ResponseEntity.ok(commandes);
    }

    /**
     * GET /api/commandes/statut/{statut}
     * Récupère les commandes par statut
     */
    @GetMapping("/statut/{statut}")
    public ResponseEntity<List<CommandeDTO>> getCommandesByStatut(
            @PathVariable StatutCommande statut) {
        logger.info("GET /api/commandes/statut/{} - Fetching commandes by statut", statut);
        List<CommandeDTO> commandes = commandeService.getCommandesByStatut(statut);
        return ResponseEntity.ok(commandes);
    }

    /**
     * GET /api/commandes/restaurant/{restaurantId}
     * Récupère les commandes d'un restaurant
     */
    @GetMapping("/restaurant/{restaurantId}")
    public ResponseEntity<List<CommandeDTO>> getCommandesByRestaurant(
            @PathVariable Long restaurantId) {
        logger.info("GET /api/commandes/restaurant/{} - Fetching commandes by restaurant",
                restaurantId);
        List<CommandeDTO> commandes = commandeService.getCommandesByRestaurant(restaurantId);
        return ResponseEntity.ok(commandes);
    }

    /**
     * GET /api/commandes/livreur/{livreurId}
     * Récupère les commandes d'un livreur
     */
    @GetMapping("/livreur/{livreurId}")
    public ResponseEntity<List<CommandeDTO>> getCommandesByLivreur(
            @PathVariable Long livreurId) {
        logger.info("GET /api/commandes/livreur/{} - Fetching commandes by livreur", livreurId);
        List<CommandeDTO> commandes = commandeService.getCommandesByLivreur(livreurId);
        return ResponseEntity.ok(commandes);
    }

    /**
     * ✅ ENDPOINT OBLIGATOIRE
     * GET /api/commandes/recentes
     * Récupère les commandes des N derniers jours
     * N est défini par la variable mes-config-ms.commandes-last
     */
    @GetMapping("/recentes")
    public ResponseEntity<Map<String, Object>> getDernieresCommandes() {
        logger.info("GET /api/commandes/recentes - Fetching recent commandes (using config)");
        List<CommandeDTO> commandes = commandeService.getDernieresCommandes();

        Map<String, Object> response = new HashMap<>();
        response.put("commandes", commandes);
        response.put("total", commandes.size());
        response.put("message", "Commandes récupérées avec succès");

        return ResponseEntity.ok(response);
    }

    /**
     * PATCH /api/commandes/{id}/statut
     * Met à jour le statut d'une commande
     */
    @PatchMapping("/{id}/statut")
    public ResponseEntity<CommandeDTO> updateStatut(
            @PathVariable Long id,
            @RequestParam StatutCommande statut) {
        logger.info("PATCH /api/commandes/{}/statut - Updating to: {}", id, statut);
        CommandeDTO commande = commandeService.updateStatut(id, statut);
        return ResponseEntity.ok(commande);
    }

    /**
     * POST /api/commandes/{commandeId}/assign-livreur/{livreurId}
     * Affecte un livreur à une commande
     */
    @PostMapping("/{commandeId}/assign-livreur/{livreurId}")
    public ResponseEntity<CommandeDTO> assignLivreur(
            @PathVariable Long commandeId,
            @PathVariable Long livreurId) {
        logger.info("POST /api/commandes/{}/assign-livreur/{}", commandeId, livreurId);
        CommandeDTO commande = commandeService.assignLivreur(commandeId, livreurId);
        return ResponseEntity.ok(commande);
    }
}