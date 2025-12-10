package com.delivery.api.dto;

import com.delivery.api.client.PlatDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

/**
 * DTO agrégé pour Restaurant avec Menu organisé par catégorie
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RestaurantMenuDTO {
    private Long id;
    private String nom;
    private String adresse;
    private String telephone;
    private String typesCuisine;
    private String horairesOuverture;
    private Boolean disponible;
    private Double rating;
    private Integer nombrePlats;
    private Map<String, List<PlatDTO>> menuParCategorie; // Organisé par catégorie
    private List<PlatDTO> platsDisponibles;
}