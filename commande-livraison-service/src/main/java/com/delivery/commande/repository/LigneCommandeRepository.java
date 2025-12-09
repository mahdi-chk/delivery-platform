package com.delivery.commande.repository;

import com.delivery.commande.model.LigneCommande;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository pour l'entité LigneCommande
 */
@Repository
public interface LigneCommandeRepository extends JpaRepository<LigneCommande, Long> {

    /**
     * Trouve les lignes d'une commande
     */
    List<LigneCommande> findByCommandeId(Long commandeId);

    /**
     * Trouve les lignes contenant un plat spécifique
     */
    List<LigneCommande> findByPlatId(Long platId);

    /**
     * Compte les lignes d'une commande
     */
    long countByCommandeId(Long commandeId);

    /**
     * Trouve les plats les plus commandés
     */
    @Query("SELECT l.platNom, l.platId, SUM(l.quantite) as total " +
            "FROM LigneCommande l " +
            "GROUP BY l.platNom, l.platId " +
            "ORDER BY total DESC")
    List<Object[]> findMostOrderedPlats();
}