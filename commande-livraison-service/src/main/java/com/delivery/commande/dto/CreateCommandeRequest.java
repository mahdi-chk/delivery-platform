package com.delivery.commande.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * DTO pour créer une commande
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateCommandeRequest {

    @NotBlank(message = "Le nom du client est obligatoire")
    @Size(max = 100, message = "Le nom ne doit pas dépasser 100 caractères")
    private String clientNom;

    @NotBlank(message = "L'adresse du client est obligatoire")
    @Size(max = 255, message = "L'adresse ne doit pas dépasser 255 caractères")
    private String clientAdresse;

    @Pattern(regexp = "^[0-9+\\-\\s()]*$", message = "Format de téléphone invalide")
    @Size(max = 20, message = "Le téléphone ne doit pas dépasser 20 caractères")
    private String clientTelephone;

    @NotNull(message = "L'ID du restaurant est obligatoire")
    private Long restaurantId;

    @NotEmpty(message = "La commande doit contenir au moins un plat")
    private List<LigneCommandeRequest> lignes;
}