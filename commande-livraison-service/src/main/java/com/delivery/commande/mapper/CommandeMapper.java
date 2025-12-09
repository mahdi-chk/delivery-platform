package com.delivery.commande.mapper;

import com.delivery.commande.dto.CommandeDTO;
import com.delivery.commande.dto.CreateCommandeRequest;
import com.delivery.commande.dto.UpdateCommandeRequest;
import com.delivery.commande.model.Commande;
import com.delivery.commande.model.StatutCommande;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

/**
 * Mapper pour convertir entre Commande et ses DTOs
 */
@Component
public class CommandeMapper {

    private final LigneCommandeMapper ligneCommandeMapper;
    private final LivreurMapper livreurMapper;

    public CommandeMapper(LigneCommandeMapper ligneCommandeMapper,
                          LivreurMapper livreurMapper) {
        this.ligneCommandeMapper = ligneCommandeMapper;
        this.livreurMapper = livreurMapper;
    }

    /**
     * Convertit une entité Commande en DTO
     */
    public CommandeDTO toDTO(Commande commande) {
        if (commande == null) {
            return null;
        }

        CommandeDTO dto = new CommandeDTO();
        dto.setId(commande.getId());
        dto.setClientNom(commande.getClientNom());
        dto.setClientAdresse(commande.getClientAdresse());
        dto.setClientTelephone(commande.getClientTelephone());
        dto.setRestaurantId(commande.getRestaurantId());
        dto.setMontantTotal(commande.getMontantTotal());
        dto.setStatut(commande.getStatut());
        dto.setDateCommande(commande.getDateCommande());
        dto.setCreatedAt(commande.getCreatedAt());
        dto.setUpdatedAt(commande.getUpdatedAt());

        // Mapper le livreur
        if (commande.getLivreur() != null) {
            dto.setLivreur(livreurMapper.toDTO(commande.getLivreur()));
        }

        // Mapper les lignes de commande
        if (commande.getLignesCommande() != null && !commande.getLignesCommande().isEmpty()) {
            dto.setLignesCommande(commande.getLignesCommande().stream()
                    .map(ligneCommandeMapper::toDTO)
                    .collect(Collectors.toList()));
        }

        return dto;
    }

    /**
     * Convertit un CreateCommandeRequest en entité Commande
     */
    public Commande toEntity(CreateCommandeRequest request) {
        if (request == null) {
            return null;
        }

        Commande commande = new Commande();
        commande.setClientNom(request.getClientNom());
        commande.setClientAdresse(request.getClientAdresse());
        commande.setClientTelephone(request.getClientTelephone());
        commande.setRestaurantId(request.getRestaurantId());
        commande.setStatut(StatutCommande.EN_ATTENTE);

        return commande;
    }

    /**
     * Met à jour une entité Commande à partir d'un UpdateCommandeRequest
     */
    public void updateEntityFromDTO(UpdateCommandeRequest request, Commande commande) {
        if (request == null || commande == null) {
            return;
        }

        if (request.getClientNom() != null) {
            commande.setClientNom(request.getClientNom());
        }
        if (request.getClientAdresse() != null) {
            commande.setClientAdresse(request.getClientAdresse());
        }
        if (request.getClientTelephone() != null) {
            commande.setClientTelephone(request.getClientTelephone());
        }
        if (request.getStatut() != null) {
            commande.setStatut(request.getStatut());
        }
    }
}