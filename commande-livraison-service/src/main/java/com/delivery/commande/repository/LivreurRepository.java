package com.delivery.commande.repository;

import com.delivery.commande.model.Livreur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository pour l'entité Livreur
 */
@Repository
public interface LivreurRepository extends JpaRepository<Livreur, Long> {

    /**
     * Trouve tous les livreurs disponibles
     */
    List<Livreur> findByDisponibleTrue();

    /**
     * Trouve les livreurs par nom
     */
    List<Livreur> findByNomContainingIgnoreCase(String nom);

    /**
     * Trouve les livreurs par type de véhicule
     */
    List<Livreur> findByVehiculeIgnoreCase(String vehicule);

    /**
     * Trouve les livreurs par position
     */
    List<Livreur> findByPositionContainingIgnoreCase(String position);

    /**
     * Trouve un livreur disponible aléatoire
     */
    @Query("SELECT l FROM Livreur l WHERE l.disponible = true ORDER BY RAND() LIMIT 1")
    Optional<Livreur> findRandomAvailableLivreur();

    /**
     * Compte les livreurs disponibles
     */
    long countByDisponibleTrue();
}