package com.delivery.restaurant.mapper;

import com.delivery.restaurant.dto.CreatePlatRequest;
import com.delivery.restaurant.dto.PlatDTO;
import com.delivery.restaurant.dto.UpdatePlatRequest;
import com.delivery.restaurant.model.Plat;
import org.springframework.stereotype.Component;

/**
 * Mapper pour convertir entre Plat et ses DTOs
 */
@Component
public class PlatMapper {

    /**
     * Convertit une entité Plat en DTO
     */
    public PlatDTO toDTO(Plat plat) {
        if (plat == null) {
            return null;
        }

        PlatDTO dto = new PlatDTO();
        dto.setId(plat.getId());
        dto.setNom(plat.getNom());
        dto.setDescription(plat.getDescription());
        dto.setPrix(plat.getPrix());
        dto.setCategorie(plat.getCategorie());
        dto.setImageUrl(plat.getImageUrl());
        dto.setDisponible(plat.getDisponible());
        dto.setCreatedAt(plat.getCreatedAt());
        dto.setUpdatedAt(plat.getUpdatedAt());

        // Informations du restaurant
        if (plat.getRestaurant() != null) {
            dto.setRestaurantId(plat.getRestaurant().getId());
            dto.setRestaurantNom(plat.getRestaurant().getNom());
        }

        return dto;
    }

    /**
     * Convertit un CreatePlatRequest en entité Plat (sans restaurant)
     */
    public Plat toEntity(CreatePlatRequest request) {
        if (request == null) {
            return null;
        }

        Plat plat = new Plat();
        plat.setNom(request.getNom());
        plat.setDescription(request.getDescription());
        plat.setPrix(request.getPrix());
        plat.setCategorie(request.getCategorie());
        plat.setImageUrl(request.getImageUrl());
        plat.setDisponible(request.getDisponible() != null ? request.getDisponible() : true);

        return plat;
    }

    /**
     * Met à jour une entité Plat à partir d'un UpdatePlatRequest
     */
    public void updateEntityFromDTO(UpdatePlatRequest request, Plat plat) {
        if (request == null || plat == null) {
            return;
        }

        if (request.getNom() != null) {
            plat.setNom(request.getNom());
        }
        if (request.getDescription() != null) {
            plat.setDescription(request.getDescription());
        }
        if (request.getPrix() != null) {
            plat.setPrix(request.getPrix());
        }
        if (request.getCategorie() != null) {
            plat.setCategorie(request.getCategorie());
        }
        if (request.getImageUrl() != null) {
            plat.setImageUrl(request.getImageUrl());
        }
        if (request.getDisponible() != null) {
            plat.setDisponible(request.getDisponible());
        }
    }
}