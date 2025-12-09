package com.delivery.commande.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO pour créer une ligne de commande
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LigneCommandeRequest {

    @NotNull(message = "L'ID du plat est obligatoire")
    private Long platId;

    @NotNull(message = "La quantité est obligatoire")
    @Min(value = 1, message = "La quantité doit être au moins 1")
    private Integer quantite;
}