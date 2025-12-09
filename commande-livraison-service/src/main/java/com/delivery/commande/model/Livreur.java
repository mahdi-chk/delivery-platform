package com.delivery.commande.model;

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
 * Entité Livreur
 */
@Entity
@Table(name = "livreur", indexes = {
        @Index(name = "idx_nom", columnList = "nom"),
        @Index(name = "idx_disponible", columnList = "disponible")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Livreur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nom;

    @Column(length = 20)
    private String telephone;

    @Column(length = 50)
    private String vehicule; // Ex: "Moto", "Vélo", "Voiture"

    @Column(nullable = false)
    private Boolean disponible = true;

    @Column(length = 100)
    private String position; // Ex: "Rabat Centre"

    // ✅ Correction: Pas de precision/scale pour DOUBLE
    @Column(columnDefinition = "DOUBLE DEFAULT 0.0")
    private Double rating = 0.0;

    @OneToMany(mappedBy = "livreur")
    private List<Commande> commandes = new ArrayList<>();

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}