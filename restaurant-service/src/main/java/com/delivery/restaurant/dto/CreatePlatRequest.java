package com.delivery.restaurant.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * DTO pour créer un plat
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreatePlatRequest {

    @NotBlank(message = "Le nom du plat est obligatoire")
    @Size(max = 100, message = "Le nom ne doit pas dépasser 100 caractères")
    private String nom;

    @Size(max = 1000, message = "La description ne doit pas dépasser 1000 caractères")
    private String description;

    @NotNull(message = "Le prix est obligatoire")
    @DecimalMin(value = "0.0", inclusive = false, message = "Le prix doit être positif")
    @Digits(integer = 8, fraction = 2, message = "Format de prix invalide")
    private BigDecimal prix;

    @Size(max = 50, message = "La catégorie ne doit pas dépasser 50 caractères")
    private String categorie;

    @Size(max = 255, message = "L'URL de l'image ne doit pas dépasser 255 caractères")
    private String imageUrl;

    private Boolean disponible = true;

    @NotNull(message = "L'ID du restaurant est obligatoire")
    private Long restaurantId;
}