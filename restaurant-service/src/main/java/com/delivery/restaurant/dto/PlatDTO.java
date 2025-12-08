package com.delivery.restaurant.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTO pour Plat (réponse)
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlatDTO {
    private Long id;
    private String nom;
    private String description;
    private BigDecimal prix;
    private String categorie;
    private String imageUrl;
    private Boolean disponible;
    private Long restaurantId;
    private String restaurantNom;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}