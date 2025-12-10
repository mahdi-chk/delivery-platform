package com.delivery.api.client;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO Livreur
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LivreurDTO {
    private Long id;
    private String nom;
    private String telephone;
    private String vehicule;
    private Boolean disponible;
    private String position;
    private Double rating;
}