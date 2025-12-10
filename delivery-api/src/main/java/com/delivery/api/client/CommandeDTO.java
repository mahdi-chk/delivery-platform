package com.delivery.api.client;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO Commande (depuis Commande Service)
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
    private String restaurantNom;
    private BigDecimal montantTotal;
    private String statut;
    private LocalDateTime dateCommande;
    private LivreurDTO livreur;
    private List<LigneCommandeDTO> lignesCommande;
}