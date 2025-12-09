package com.delivery.commande.service;

import com.delivery.commande.dto.CommandeDTO;
import com.delivery.commande.dto.CreateCommandeRequest;
import com.delivery.commande.dto.UpdateCommandeRequest;
import com.delivery.commande.model.StatutCommande;

import java.util.List;

/**
 * Interface du service Commande
 */
public interface CommandeService {

    List<CommandeDTO> getAllCommandes();

    CommandeDTO getCommandeById(Long id);

    CommandeDTO createCommande(CreateCommandeRequest request);

    CommandeDTO updateCommande(Long id, UpdateCommandeRequest request);

    void deleteCommande(Long id);

    List<CommandeDTO> getCommandesByClient(String clientNom);

    List<CommandeDTO> getCommandesByStatut(StatutCommande statut);

    List<CommandeDTO> getCommandesByRestaurant(Long restaurantId);

    List<CommandeDTO> getCommandesByLivreur(Long livreurId);

    /**
     * ✅ Méthode obligatoire utilisant la variable mes-config-ms.commandes-last
     */
    List<CommandeDTO> getDernieresCommandes();

    CommandeDTO updateStatut(Long id, StatutCommande statut);

    CommandeDTO assignLivreur(Long commandeId, Long livreurId);
}