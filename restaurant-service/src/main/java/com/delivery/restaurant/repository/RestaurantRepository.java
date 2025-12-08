package com.delivery.restaurant.repository;

import com.delivery.restaurant.model.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository pour l'entité Restaurant
 */
@Repository
public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {

    /**
     * Trouve tous les restaurants disponibles
     */
    List<Restaurant> findByDisponibleTrue();

    /**
     * Recherche par nom (insensible à la casse)
     */
    List<Restaurant> findByNomContainingIgnoreCase(String nom);

    /**
     * Recherche par type de cuisine
     */
    List<Restaurant> findByTypesCuisineContainingIgnoreCase(String typeCuisine);

    /**
     * Recherche par rating minimum
     */
    List<Restaurant> findByRatingGreaterThanEqual(Double rating);

    /**
     * Recherche combinée : disponible + type cuisine
     */
    List<Restaurant> findByDisponibleTrueAndTypesCuisineContainingIgnoreCase(String typeCuisine);

    /**
     * Vérifie si un restaurant existe par nom
     */
    boolean existsByNomIgnoreCase(String nom);

    /**
     * Recherche avancée avec JPQL
     */
    @Query("SELECT r FROM Restaurant r WHERE " +
            "(:nom IS NULL OR LOWER(r.nom) LIKE LOWER(CONCAT('%', :nom, '%'))) AND " +
            "(:typeCuisine IS NULL OR LOWER(r.typesCuisine) LIKE LOWER(CONCAT('%', :typeCuisine, '%'))) AND " +
            "(:disponible IS NULL OR r.disponible = :disponible)")
    List<Restaurant> rechercheAvancee(
            @Param("nom") String nom,
            @Param("typeCuisine") String typeCuisine,
            @Param("disponible") Boolean disponible
    );
}