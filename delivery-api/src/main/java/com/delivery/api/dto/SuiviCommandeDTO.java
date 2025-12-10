package com.delivery.api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO pour le suivi en temps réel d'une commande
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SuiviCommandeDTO {
    private Long commandeId;
    private String statut;
    private String statutLibelle;
    private LocalDateTime dateCommande;
    private String restaurantNom;
    private String livreurNom;
    private String livreurTelephone;
    private String livreurPosition;
    private Integer pourcentageProgression;
    private List<EtapeSuivi> historique;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class EtapeSuivi {
        private String statut;
        private String libelle;
        private LocalDateTime date;
        private Boolean complete;
    }
}