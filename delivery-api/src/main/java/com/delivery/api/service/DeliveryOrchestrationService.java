package com.delivery.api.service;

import com.delivery.api.client.RestaurantDTO;
import com.delivery.api.dto.CommandeCompleteDTO;
import com.delivery.api.dto.CreateCommandeCompletRequest;
import com.delivery.api.dto.RestaurantMenuDTO;
import com.delivery.api.dto.SuiviCommandeDTO;

import java.util.List;

/**
 * Interface du service d'orchestration
 */
public interface DeliveryOrchestrationService {

    /**
     * Récupère tous les restaurants disponibles
     */
    List<RestaurantDTO> getAllRestaurantsDisponibles();

    /**
     * Récupère un restaurant avec son menu organisé
     */
    RestaurantMenuDTO getRestaurantAvecMenu(Long restaurantId);

    /**
     * Crée une commande complète (validation + création)
     */
    CommandeCompleteDTO creerCommandeComplete(CreateCommandeCompletRequest request);

    /**
     * Récupère le suivi d'une commande
     */
    SuiviCommandeDTO getSuiviCommande(Long commandeId);

    /**
     * Récupère l'historique des commandes d'un client
     */
    List<CommandeCompleteDTO> getHistoriqueClient(String clientNom);
}