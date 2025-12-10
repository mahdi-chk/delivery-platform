package com.delivery.api.dto;

import com.delivery.api.client.LigneCommandeDTO;
import com.delivery.api.client.LivreurDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO agrégé pour Commande complète avec toutes les infos
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CommandeCompleteDTO {
    private Long id;
    private String clientNom;
    private String clientAdresse;
    private String clientTelephone;

    // Infos Restaurant
    private Long restaurantId;
    private String restaurantNom;
    private String restaurantAdresse;
    private String restaurantTelephone;

    // Infos Commande
    private BigDecimal montantTotal;
    private String statut;
    private LocalDateTime dateCommande;

    // Infos Livreur
    private LivreurDTO livreur;

    // Détails
    private List<LigneCommandeDTO> lignesCommande;

    // Métadonnées
    private String tempsEstime;
    private Boolean peutAnnuler;
}