package com.delivery.restaurant.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Entité Restaurant
 * Représente un restaurant avec ses informations de base
 */
@Entity
@Table(name = "restaurant", indexes = {
        @Index(name = "idx_nom", columnList = "nom"),
        @Index(name = "idx_disponible", columnList = "disponible"),
        @Index(name = "idx_types_cuisine", columnList = "types_cuisine")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Restaurant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nom;

    @Column(length = 255)
    private String adresse;

    @Column(length = 20)
    private String telephone;

    @Column(name = "types_cuisine", length = 100)
    private String typesCuisine; // Ex: "Italien, Pizza, Pâtes"

    @Column(name = "horaires_ouverture", length = 100)
    private String horairesOuverture; // Ex: "Lun-Dim: 11h-23h"

    @Column(nullable = false)
    private Boolean disponible = true;

    @Column(columnDefinition = "DOUBLE DEFAULT 0.0")
    private Double rating = 0.0; // Note sur 5

    @OneToMany(mappedBy = "restaurant", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Plat> plats = new ArrayList<>();

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Méthodes utilitaires
    public void addPlat(Plat plat) {
        plats.add(plat);
        plat.setRestaurant(this);
    }

    public void removePlat(Plat plat) {
        plats.remove(plat);
        plat.setRestaurant(null);
    }
}