package com.delivery.commande.client;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO Restaurant (depuis Restaurant Service)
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
}