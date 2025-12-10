package com.delivery.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * DTO pour créer une commande complète depuis le frontend
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateCommandeCompletRequest {

    @NotBlank(message = "Le nom du client est obligatoire")
    private String clientNom;

    @NotBlank(message = "L'adresse est obligatoire")
    private String clientAdresse;

    private String clientTelephone;

    @NotNull(message = "Le restaurant est obligatoire")
    private Long restaurantId;

    @NotEmpty(message = "Le panier ne peut pas être vide")
    private List<PanierItem> items;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PanierItem {
        @NotNull
        private Long platId;

        @NotNull
        private Integer quantite;
    }
}