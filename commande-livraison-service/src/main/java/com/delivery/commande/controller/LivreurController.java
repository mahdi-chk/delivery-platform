package com.delivery.commande.controller;

import com.delivery.commande.dto.CreateLivreurRequest;
import com.delivery.commande.dto.LivreurDTO;
import com.delivery.commande.dto.UpdateLivreurRequest;
import com.delivery.commande.service.LivreurService;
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
 * Controller REST pour la gestion des livreurs
 */
@RestController
@RequestMapping("/api/livreurs")
@CrossOrigin(origins = "*")
public class LivreurController {

    private static final Logger logger = LoggerFactory.getLogger(LivreurController.class);

    private final LivreurService livreurService;

    public LivreurController(LivreurService livreurService) {
        this.livreurService = livreurService;
    }

    /**
     * GET /api/livreurs
     * Récupère tous les livreurs
     */
    @GetMapping
    public ResponseEntity<List<LivreurDTO>> getAllLivreurs() {
        logger.info("GET /api/livreurs - Fetching all livreurs");
        List<LivreurDTO> livreurs = livreurService.getAllLivreurs();
        return ResponseEntity.ok(livreurs);
    }

    /**
     * GET /api/livreurs/{id}
     * Récupère un livreur par son ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<LivreurDTO> getLivreurById(@PathVariable Long id) {
        logger.info("GET /api/livreurs/{} - Fetching livreur by id", id);
        LivreurDTO livreur = livreurService.getLivreurById(id);
        return ResponseEntity.ok(livreur);
    }

    /**
     * POST /api/livreurs
     * Crée un nouveau livreur
     */
    @PostMapping
    public ResponseEntity<LivreurDTO> createLivreur(
            @Valid @RequestBody CreateLivreurRequest request) {
        logger.info("POST /api/livreurs - Creating new livreur: {}", request.getNom());
        LivreurDTO createdLivreur = livreurService.createLivreur(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdLivreur);
    }

    /**
     * PUT /api/livreurs/{id}
     * Met à jour un livreur
     */
    @PutMapping("/{id}")
    public ResponseEntity<LivreurDTO> updateLivreur(
            @PathVariable Long id,
            @Valid @RequestBody UpdateLivreurRequest request) {
        logger.info("PUT /api/livreurs/{} - Updating livreur", id);
        LivreurDTO updatedLivreur = livreurService.updateLivreur(id, request);
        return ResponseEntity.ok(updatedLivreur);
    }

    /**
     * DELETE /api/livreurs/{id}
     * Supprime un livreur
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteLivreur(@PathVariable Long id) {
        logger.info("DELETE /api/livreurs/{} - Deleting livreur", id);
        livreurService.deleteLivreur(id);

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Livreur supprimé avec succès");
        response.put("id", id);

        return ResponseEntity.ok(response);
    }

    /**
     * GET /api/livreurs/disponibles
     * Récupère les livreurs disponibles
     */
    @GetMapping("/disponibles")
    public ResponseEntity<List<LivreurDTO>> getAvailableLivreurs() {
        logger.info("GET /api/livreurs/disponibles - Fetching available livreurs");
        List<LivreurDTO> livreurs = livreurService.getAvailableLivreurs();
        return ResponseEntity.ok(livreurs);
    }

    /**
     * POST /api/livreurs/assign-random
     * Affecte un livreur disponible aléatoire
     */
    @PostMapping("/assign-random")
    public ResponseEntity<LivreurDTO> assignRandomLivreur() {
        logger.info("POST /api/livreurs/assign-random - Assigning random livreur");
        LivreurDTO livreur = livreurService.assignRandomAvailableLivreur();
        return ResponseEntity.ok(livreur);
    }

    /**
     * PATCH /api/livreurs/{id}/toggle-disponibilite
     * Inverse la disponibilité d'un livreur
     */
    @PatchMapping("/{id}/toggle-disponibilite")
    public ResponseEntity<LivreurDTO> toggleDisponibilite(@PathVariable Long id) {
        logger.info("PATCH /api/livreurs/{}/toggle-disponibilite", id);
        LivreurDTO livreur = livreurService.toggleDisponibilite(id);
        return ResponseEntity.ok(livreur);
    }

    /**
     * GET /api/livreurs/search/nom?q={nom}
     * Recherche par nom
     */
    @GetMapping("/search/nom")
    public ResponseEntity<List<LivreurDTO>> searchByName(@RequestParam("q") String nom) {
        logger.info("GET /api/livreurs/search/nom?q={} - Searching by name", nom);
        List<LivreurDTO> livreurs = livreurService.searchByName(nom);
        return ResponseEntity.ok(livreurs);
    }

    /**
     * GET /api/livreurs/search/vehicule?type={vehicule}
     * Recherche par type de véhicule
     */
    @GetMapping("/search/vehicule")
    public ResponseEntity<List<LivreurDTO>> searchByVehicule(
            @RequestParam("type") String vehicule) {
        logger.info("GET /api/livreurs/search/vehicule?type={} - Searching by vehicule", vehicule);
        List<LivreurDTO> livreurs = livreurService.searchByVehicule(vehicule);
        return ResponseEntity.ok(livreurs);
    }
}