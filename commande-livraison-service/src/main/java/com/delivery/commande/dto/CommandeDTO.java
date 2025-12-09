package com.delivery.commande.dto;

import com.delivery.commande.model.StatutCommande;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO pour Commande (réponse)
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CommandeDTO {
    private Long id;
    private String clientNom;
    private String clientAdresse;
    private String clientTelephone;
    private Long restaurantId;
    private String restaurantNom; // Récupéré via Feign
    private BigDecimal montantTotal;
    private StatutCommande statut;
    private LocalDateTime dateCommande;
    private LivreurDTO livreur;
    private List<LigneCommandeDTO> lignesCommande;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}