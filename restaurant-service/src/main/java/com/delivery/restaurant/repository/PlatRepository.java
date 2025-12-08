package com.delivery.restaurant.repository;

import com.delivery.restaurant.model.Plat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

/**
 * Repository pour l'entité Plat
 */
@Repository
public interface PlatRepository extends JpaRepository<Plat, Long> {

    /**
     * Trouve tous les plats d'un restaurant
     */
    List<Plat> findByRestaurantId(Long restaurantId);

    /**
     * Trouve les plats disponibles d'un restaurant
     */
    List<Plat> findByRestaurantIdAndDisponibleTrue(Long restaurantId);

    /**
     * Recherche par catégorie
     */
    List<Plat> findByCategorieIgnoreCase(String categorie);

    /**
     * Recherche par nom (insensible à la casse)
     */
    List<Plat> findByNomContainingIgnoreCase(String nom);

    /**
     * Trouve les plats dans une fourchette de prix
     */
    List<Plat> findByPrixBetween(BigDecimal prixMin, BigDecimal prixMax);

    /**
     * Trouve les plats disponibles d'une catégorie pour un restaurant
     */
    List<Plat> findByRestaurantIdAndCategorieAndDisponibleTrue(
            Long restaurantId,
            String categorie
    );

    /**
     * Compte les plats d'un restaurant
     */
    long countByRestaurantId(Long restaurantId);

    /**
     * Recherche avancée
     */
    @Query("SELECT p FROM Plat p WHERE " +
            "(:restaurantId IS NULL OR p.restaurant.id = :restaurantId) AND " +
            "(:nom IS NULL OR LOWER(p.nom) LIKE LOWER(CONCAT('%', :nom, '%'))) AND " +
            "(:categorie IS NULL OR LOWER(p.categorie) = LOWER(:categorie)) AND " +
            "(:prixMax IS NULL OR p.prix <= :prixMax) AND " +
            "(:disponible IS NULL OR p.disponible = :disponible)")
    List<Plat> rechercheAvancee(
            @Param("restaurantId") Long restaurantId,
            @Param("nom") String nom,
            @Param("categorie") String categorie,
            @Param("prixMax") BigDecimal prixMax,
            @Param("disponible") Boolean disponible
    );
}