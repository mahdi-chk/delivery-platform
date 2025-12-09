package com.delivery.commande.repository;

import com.delivery.commande.model.Commande;
import com.delivery.commande.model.StatutCommande;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Repository pour l'entité Commande
 */
@Repository
public interface CommandeRepository extends JpaRepository<Commande, Long> {

    /**
     * Trouve les commandes d'un client
     */
    List<Commande> findByClientNomContainingIgnoreCase(String clientNom);

    /**
     * Trouve les commandes par statut
     */
    List<Commande> findByStatut(StatutCommande statut);

    /**
     * Trouve les commandes d'un restaurant
     */
    List<Commande> findByRestaurantId(Long restaurantId);

    /**
     * Trouve les commandes d'un livreur
     */
    List<Commande> findByLivreurId(Long livreurId);

    /**
     * Trouve les commandes après une date donnée
     */
    List<Commande> findByDateCommandeAfter(LocalDateTime date);

    /**
     * Trouve les commandes entre deux dates
     */
    List<Commande> findByDateCommandeBetween(LocalDateTime debut, LocalDateTime fin);

    /**
     * Trouve les commandes récentes d'un client
     */
    List<Commande> findByClientNomContainingIgnoreCaseOrderByDateCommandeDesc(String clientNom);

    /**
     * Compte les commandes par statut
     */
    long countByStatut(StatutCommande statut);

    /**
     * Recherche avancée
     */
    @Query("SELECT c FROM Commande c WHERE " +
            "(:clientNom IS NULL OR LOWER(c.clientNom) LIKE LOWER(CONCAT('%', :clientNom, '%'))) AND " +
            "(:statut IS NULL OR c.statut = :statut) AND " +
            "(:restaurantId IS NULL OR c.restaurantId = :restaurantId) AND " +
            "(:livreurId IS NULL OR c.livreur.id = :livreurId)")
    List<Commande> rechercheAvancee(
            @Param("clientNom") String clientNom,
            @Param("statut") StatutCommande statut,
            @Param("restaurantId") Long restaurantId,
            @Param("livreurId") Long livreurId
    );
}