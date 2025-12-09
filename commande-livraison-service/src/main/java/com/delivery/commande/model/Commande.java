package com.delivery.commande.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Entité Commande
 */
@Entity
@Table(name = "commande", indexes = {
        @Index(name = "idx_client", columnList = "client_nom"),
        @Index(name = "idx_statut", columnList = "statut"),
        @Index(name = "idx_date", columnList = "date_commande"),
        @Index(name = "idx_restaurant", columnList = "restaurant_id"),
        @Index(name = "idx_livreur", columnList = "livreur_id")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Commande {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "client_nom", nullable = false, length = 100)
    private String clientNom;

    @Column(name = "client_adresse", nullable = false, length = 255)
    private String clientAdresse;

    @Column(name = "client_telephone", length = 20)
    private String clientTelephone;

    @Column(name = "restaurant_id", nullable = false)
    private Long restaurantId;

    @Column(name = "montant_total", precision = 10, scale = 2)
    private BigDecimal montantTotal;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private StatutCommande statut = StatutCommande.EN_ATTENTE;

    @Column(name = "date_commande")
    @CreationTimestamp
    private LocalDateTime dateCommande;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "livreur_id")
    private Livreur livreur;

    @OneToMany(mappedBy = "commande", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LigneCommande> lignesCommande = new ArrayList<>();

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Méthodes utilitaires
    public void addLigneCommande(LigneCommande ligne) {
        lignesCommande.add(ligne);
        ligne.setCommande(this);
    }

    public void removeLigneCommande(LigneCommande ligne) {
        lignesCommande.remove(ligne);
        ligne.setCommande(null);
    }

    /**
     * Calcule le montant total de la commande
     */
    public void calculerMontantTotal() {
        this.montantTotal = lignesCommande.stream()
                .map(ligne -> ligne.getPrixUnitaire()
                        .multiply(BigDecimal.valueOf(ligne.getQuantite())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}