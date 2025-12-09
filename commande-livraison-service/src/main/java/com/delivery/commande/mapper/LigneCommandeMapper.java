package com.delivery.commande.mapper;

import com.delivery.commande.dto.LigneCommandeDTO;
import com.delivery.commande.model.LigneCommande;
import org.springframework.stereotype.Component;

/**
 * Mapper pour convertir entre LigneCommande et ses DTOs
 */
@Component
public class LigneCommandeMapper {

    /**
     * Convertit une entité LigneCommande en DTO
     */
    public LigneCommandeDTO toDTO(LigneCommande ligne) {
        if (ligne == null) {
            return null;
        }

        LigneCommandeDTO dto = new LigneCommandeDTO();
        dto.setId(ligne.getId());
        dto.setPlatNom(ligne.getPlatNom());
        dto.setPlatId(ligne.getPlatId());
        dto.setQuantite(ligne.getQuantite());
        dto.setPrixUnitaire(ligne.getPrixUnitaire());
        dto.setSousTotal(ligne.getSousTotal());

        return dto;
    }
}