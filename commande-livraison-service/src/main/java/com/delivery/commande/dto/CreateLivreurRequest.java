package com.delivery.commande.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO pour créer un livreur
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateLivreurRequest {

    @NotBlank(message = "Le nom du livreur est obligatoire")
    @Size(max = 100, message = "Le nom ne doit pas dépasser 100 caractères")
    private String nom;

    @Pattern(regexp = "^[0-9+\\-\\s()]*$", message = "Format de téléphone invalide")
    @Size(max = 20, message = "Le téléphone ne doit pas dépasser 20 caractères")
    private String telephone;

    @Size(max = 50, message = "Le véhicule ne doit pas dépasser 50 caractères")
    private String vehicule;

    private Boolean disponible = true;

    @Size(max = 100, message = "La position ne doit pas dépasser 100 caractères")
    private String position;

    @DecimalMin(value = "0.0", message = "Le rating ne peut pas être négatif")
    @DecimalMax(value = "5.0", message = "Le rating ne peut pas dépasser 5.0")
    private Double rating = 0.0;
}