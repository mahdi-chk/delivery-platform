package com.delivery.commande.dto;

import com.delivery.commande.model.StatutCommande;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO pour mettre à jour une commande
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateCommandeRequest {

    @Size(max = 100, message = "Le nom ne doit pas dépasser 100 caractères")
    private String clientNom;

    @Size(max = 255, message = "L'adresse ne doit pas dépasser 255 caractères")
    private String clientAdresse;

    @Size(max = 20, message = "Le téléphone ne doit pas dépasser 20 caractères")
    private String clientTelephone;

    private StatutCommande statut;

    private Long livreurId;
}