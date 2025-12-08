package com.delivery.restaurant.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO pour Restaurant (réponse)
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RestaurantDTO {
    private Long id;
    private String nom;
    private String adresse;
    private String telephone;
    private String typesCuisine;
    private String horairesOuverture;
    private Boolean disponible;
    private Double rating;
    private Integer nombrePlats;
    private List<PlatDTO> plats;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}