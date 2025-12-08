package com.delivery.restaurant.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO pour créer un restaurant
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateRestaurantRequest {

    @NotBlank(message = "Le nom du restaurant est obligatoire")
    @Size(max = 100, message = "Le nom ne doit pas dépasser 100 caractères")
    private String nom;

    @Size(max = 255, message = "L'adresse ne doit pas dépasser 255 caractères")
    private String adresse;

    @Pattern(regexp = "^[0-9+\\-\\s()]*$", message = "Format de téléphone invalide")
    @Size(max = 20, message = "Le téléphone ne doit pas dépasser 20 caractères")
    private String telephone;

    @Size(max = 100, message = "Les types de cuisine ne doivent pas dépasser 100 caractères")
    private String typesCuisine;

    @Size(max = 100, message = "Les horaires ne doivent pas dépasser 100 caractères")
    private String horairesOuverture;

    private Boolean disponible = true;

    @DecimalMin(value = "0.0", message = "Le rating ne peut pas être négatif")
    @DecimalMax(value = "5.0", message = "Le rating ne peut pas dépasser 5.0")
    private Double rating = 0.0;
}