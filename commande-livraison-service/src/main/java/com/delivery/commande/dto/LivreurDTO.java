package com.delivery.commande.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * DTO pour Livreur (réponse)
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LivreurDTO {
    private Long id;
    private String nom;
    private String telephone;
    private String vehicule;
    private Boolean disponible;
    private String position;
    private Double rating;
    private Integer nombreCommandesEnCours;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}