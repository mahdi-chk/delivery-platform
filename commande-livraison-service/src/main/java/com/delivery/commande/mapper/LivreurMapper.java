package com.delivery.commande.mapper;

import com.delivery.commande.dto.CreateLivreurRequest;
import com.delivery.commande.dto.LivreurDTO;
import com.delivery.commande.dto.UpdateLivreurRequest;
import com.delivery.commande.model.Livreur;
import com.delivery.commande.model.StatutCommande;
import org.springframework.stereotype.Component;

/**
 * Mapper pour convertir entre Livreur et ses DTOs
 */
@Component
public class LivreurMapper {

    /**
     * Convertit une entité Livreur en DTO
     */
    public LivreurDTO toDTO(Livreur livreur) {
        if (livreur == null) {
            return null;
        }

        LivreurDTO dto = new LivreurDTO();
        dto.setId(livreur.getId());
        dto.setNom(livreur.getNom());
        dto.setTelephone(livreur.getTelephone());
        dto.setVehicule(livreur.getVehicule());
        dto.setDisponible(livreur.getDisponible());
        dto.setPosition(livreur.getPosition());
        dto.setRating(livreur.getRating());
        dto.setCreatedAt(livreur.getCreatedAt());
        dto.setUpdatedAt(livreur.getUpdatedAt());

        // Compter les commandes en cours
        if (livreur.getCommandes() != null) {
            int commandesEnCours = (int) livreur.getCommandes().stream()
                    .filter(c -> c.getStatut() == StatutCommande.EN_LIVRAISON)
                    .count();
            dto.setNombreCommandesEnCours(commandesEnCours);
        } else {
            dto.setNombreCommandesEnCours(0);
        }

        return dto;
    }

    /**
     * Convertit un CreateLivreurRequest en entité Livreur
     */
    public Livreur toEntity(CreateLivreurRequest request) {
        if (request == null) {
            return null;
        }

        Livreur livreur = new Livreur();
        livreur.setNom(request.getNom());
        livreur.setTelephone(request.getTelephone());
        livreur.setVehicule(request.getVehicule());
        livreur.setDisponible(request.getDisponible() != null ? request.getDisponible() : true);
        livreur.setPosition(request.getPosition());
        livreur.setRating(request.getRating() != null ? request.getRating() : 0.0);

        return livreur;
    }

    /**
     * Met à jour une entité Livreur à partir d'un UpdateLivreurRequest
     */
    public void updateEntityFromDTO(UpdateLivreurRequest request, Livreur livreur) {
        if (request == null || livreur == null) {
            return;
        }

        if (request.getNom() != null) {
            livreur.setNom(request.getNom());
        }
        if (request.getTelephone() != null) {
            livreur.setTelephone(request.getTelephone());
        }
        if (request.getVehicule() != null) {
            livreur.setVehicule(request.getVehicule());
        }
        if (request.getDisponible() != null) {
            livreur.setDisponible(request.getDisponible());
        }
        if (request.getPosition() != null) {
            livreur.setPosition(request.getPosition());
        }
        if (request.getRating() != null) {
            livreur.setRating(request.getRating());
        }
    }
}