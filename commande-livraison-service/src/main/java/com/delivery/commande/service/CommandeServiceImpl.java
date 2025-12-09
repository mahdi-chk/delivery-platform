package com.delivery.commande.service;

import com.delivery.commande.client.PlatDTO;
import com.delivery.commande.client.RestaurantClient;
import com.delivery.commande.client.RestaurantDTO;
import com.delivery.commande.config.CommandeConfig;
import com.delivery.commande.dto.CommandeDTO;
import com.delivery.commande.dto.CreateCommandeRequest;
import com.delivery.commande.dto.LigneCommandeRequest;
import com.delivery.commande.dto.UpdateCommandeRequest;
import com.delivery.commande.exception.BadRequestException;
import com.delivery.commande.exception.ResourceNotFoundException;
import com.delivery.commande.mapper.CommandeMapper;
import com.delivery.commande.model.Commande;
import com.delivery.commande.model.LigneCommande;
import com.delivery.commande.model.Livreur;
import com.delivery.commande.model.StatutCommande;
import com.delivery.commande.repository.CommandeRepository;
import com.delivery.commande.repository.LivreurRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Implémentation du service Commande
 */
@Service
@Transactional
public class CommandeServiceImpl implements CommandeService {

    private static final Logger logger = LoggerFactory.getLogger(CommandeServiceImpl.class);

    private final CommandeRepository commandeRepository;
    private final LivreurRepository livreurRepository;
    private final CommandeMapper commandeMapper;
    private final RestaurantClient restaurantClient;
    private final CommandeConfig commandeConfig;

    public CommandeServiceImpl(CommandeRepository commandeRepository,
                               LivreurRepository livreurRepository,
                               CommandeMapper commandeMapper,
                               RestaurantClient restaurantClient,
                               CommandeConfig commandeConfig) {
        this.commandeRepository = commandeRepository;
        this.livreurRepository = livreurRepository;
        this.commandeMapper = commandeMapper;
        this.restaurantClient = restaurantClient;
        this.commandeConfig = commandeConfig;
    }

    @Override
    @Transactional(readOnly = true)
    public List<CommandeDTO> getAllCommandes() {
        logger.info("Fetching all commandes");
        return commandeRepository.findAll().stream()
                .map(commande -> enrichCommandeDTO(commandeMapper.toDTO(commande)))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public CommandeDTO getCommandeById(Long id) {
        logger.info("Fetching commande with id: {}", id);
        Commande commande = commandeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Commande", "id", id));
        return enrichCommandeDTO(commandeMapper.toDTO(commande));
    }

    @Override
    public CommandeDTO createCommande(CreateCommandeRequest request) {
        logger.info("Creating new commande for client: {}", request.getClientNom());

        // 1. Vérifier que le restaurant existe via Feign
        RestaurantDTO restaurant;
        try {
            restaurant = restaurantClient.getRestaurant(request.getRestaurantId());
            if (!restaurant.getDisponible()) {
                throw new BadRequestException("Le restaurant n'est pas disponible actuellement");
            }
        } catch (Exception e) {
            logger.error("Error fetching restaurant: {}", e.getMessage());
            throw new BadRequestException("Impossible de vérifier le restaurant");
        }

        // 2. Créer la commande
        Commande commande = commandeMapper.toEntity(request);

        // 3. Ajouter les lignes de commande avec validation des plats
        for (LigneCommandeRequest ligneRequest : request.getLignes()) {
            try {
                PlatDTO plat = restaurantClient.getPlat(ligneRequest.getPlatId());

                if (!plat.getDisponible()) {
                    throw new BadRequestException(
                            "Le plat '" + plat.getNom() + "' n'est pas disponible");
                }

                LigneCommande ligne = new LigneCommande();
                ligne.setPlatId(plat.getId());
                ligne.setPlatNom(plat.getNom());
                ligne.setQuantite(ligneRequest.getQuantite());
                ligne.setPrixUnitaire(plat.getPrix());

                commande.addLigneCommande(ligne);
            } catch (Exception e) {
                logger.error("Error fetching plat {}: {}", ligneRequest.getPlatId(), e.getMessage());
                throw new BadRequestException(
                        "Impossible de vérifier le plat ID: " + ligneRequest.getPlatId());
            }
        }

        // 4. Calculer le montant total
        commande.calculerMontantTotal();

        // 5. Affecter un livreur disponible automatiquement
        livreurRepository.findRandomAvailableLivreur().ifPresent(commande::setLivreur);

        // 6. Sauvegarder
        Commande savedCommande = commandeRepository.save(commande);
        logger.info("Commande created successfully with id: {}", savedCommande.getId());

        return enrichCommandeDTO(commandeMapper.toDTO(savedCommande));
    }

    @Override
    public CommandeDTO updateCommande(Long id, UpdateCommandeRequest request) {
        logger.info("Updating commande with id: {}", id);

        Commande commande = commandeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Commande", "id", id));

        commandeMapper.updateEntityFromDTO(request, commande);

        // Si un nouveau livreur est assigné
        if (request.getLivreurId() != null) {
            Livreur livreur = livreurRepository.findById(request.getLivreurId())
                    .orElseThrow(() -> new ResourceNotFoundException("Livreur", "id", request.getLivreurId()));
            commande.setLivreur(livreur);
        }

        Commande updatedCommande = commandeRepository.save(commande);
        logger.info("Commande updated successfully with id: {}", id);

        return enrichCommandeDTO(commandeMapper.toDTO(updatedCommande));
    }

    @Override
    public void deleteCommande(Long id) {
        logger.info("Deleting commande with id: {}", id);

        Commande commande = commandeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Commande", "id", id));

        commandeRepository.delete(commande);
        logger.info("Commande deleted successfully with id: {}", id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CommandeDTO> getCommandesByClient(String clientNom) {
        logger.info("Fetching commandes for client: {}", clientNom);
        return commandeRepository.findByClientNomContainingIgnoreCase(clientNom).stream()
                .map(commande -> enrichCommandeDTO(commandeMapper.toDTO(commande)))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<CommandeDTO> getCommandesByStatut(StatutCommande statut) {
        logger.info("Fetching commandes by statut: {}", statut);
        return commandeRepository.findByStatut(statut).stream()
                .map(commande -> enrichCommandeDTO(commandeMapper.toDTO(commande)))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<CommandeDTO> getCommandesByRestaurant(Long restaurantId) {
        logger.info("Fetching commandes for restaurant: {}", restaurantId);
        return commandeRepository.findByRestaurantId(restaurantId).stream()
                .map(commande -> enrichCommandeDTO(commandeMapper.toDTO(commande)))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<CommandeDTO> getCommandesByLivreur(Long livreurId) {
        logger.info("Fetching commandes for livreur: {}", livreurId);
        return commandeRepository.findByLivreurId(livreurId).stream()
                .map(commande -> enrichCommandeDTO(commandeMapper.toDTO(commande)))
                .collect(Collectors.toList());
    }

    /**
     * ✅ MÉTHODE OBLIGATOIRE: Utilise la variable mes-config-ms.commandes-last
     * Récupère les commandes des N derniers jours (N défini dans la configuration)
     */
    @Override
    @Transactional(readOnly = true)
    public List<CommandeDTO> getDernieresCommandes() {
        int nombreJours = commandeConfig.getCommandesLast();
        logger.info("Fetching commandes from last {} days (from config)", nombreJours);

        LocalDateTime dateDebut = LocalDateTime.now().minusDays(nombreJours);

        return commandeRepository.findByDateCommandeAfter(dateDebut).stream()
                .map(commande -> enrichCommandeDTO(commandeMapper.toDTO(commande)))
                .collect(Collectors.toList());
    }

    @Override
    public CommandeDTO updateStatut(Long id, StatutCommande statut) {
        logger.info("Updating statut for commande {}: {}", id, statut);

        Commande commande = commandeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Commande", "id", id));

        commande.setStatut(statut);

        // Si la commande est livrée, libérer le livreur
        if (statut == StatutCommande.LIVREE && commande.getLivreur() != null) {
            commande.getLivreur().setDisponible(true);
        }

        Commande updatedCommande = commandeRepository.save(commande);
        logger.info("Commande statut updated successfully");

        return enrichCommandeDTO(commandeMapper.toDTO(updatedCommande));
    }

    @Override
    public CommandeDTO assignLivreur(Long commandeId, Long livreurId) {
        logger.info("Assigning livreur {} to commande {}", livreurId, commandeId);

        Commande commande = commandeRepository.findById(commandeId)
                .orElseThrow(() -> new ResourceNotFoundException("Commande", "id", commandeId));

        Livreur livreur = livreurRepository.findById(livreurId)
                .orElseThrow(() -> new ResourceNotFoundException("Livreur", "id", livreurId));

        if (!livreur.getDisponible()) {
            throw new BadRequestException("Le livreur n'est pas disponible");
        }

        commande.setLivreur(livreur);
        livreur.setDisponible(false);

        Commande updatedCommande = commandeRepository.save(commande);
        logger.info("Livreur assigned successfully");

        return enrichCommandeDTO(commandeMapper.toDTO(updatedCommande));
    }

    /**
     * Enrichit un CommandeDTO avec le nom du restaurant via Feign
     */
    private CommandeDTO enrichCommandeDTO(CommandeDTO dto) {
        try {
            RestaurantDTO restaurant = restaurantClient.getRestaurant(dto.getRestaurantId());
            dto.setRestaurantNom(restaurant.getNom());
        } catch (Exception e) {
            logger.warn("Could not fetch restaurant name for id: {}", dto.getRestaurantId());
            dto.setRestaurantNom("Restaurant inconnu");
        }
        return dto;
    }
}