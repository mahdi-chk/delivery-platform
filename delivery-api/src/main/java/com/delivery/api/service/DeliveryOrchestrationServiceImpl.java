package com.delivery.api.service;

import com.delivery.api.client.*;
import com.delivery.api.dto.CommandeCompleteDTO;
import com.delivery.api.dto.CreateCommandeCompletRequest;
import com.delivery.api.dto.RestaurantMenuDTO;
import com.delivery.api.dto.SuiviCommandeDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Service d'orchestration pour l'agrégation des données
 */
@Service
public class DeliveryOrchestrationServiceImpl implements DeliveryOrchestrationService {

    private static final Logger logger = LoggerFactory.getLogger(DeliveryOrchestrationServiceImpl.class);

    private final RestaurantClient restaurantClient;
    private final CommandeClient commandeClient;

    public DeliveryOrchestrationServiceImpl(RestaurantClient restaurantClient,
                                            CommandeClient commandeClient) {
        this.restaurantClient = restaurantClient;
        this.commandeClient = commandeClient;
    }

    @Override
    public List<RestaurantDTO> getAllRestaurantsDisponibles() {
        logger.info("Fetching all available restaurants");

        List<RestaurantDTO> restaurants = restaurantClient.getAllRestaurants();

        // Filtrer uniquement les restaurants disponibles
        return restaurants.stream()
                .filter(RestaurantDTO::getDisponible)
                .collect(Collectors.toList());
    }

    @Override
    public RestaurantMenuDTO getRestaurantAvecMenu(Long restaurantId) {
        logger.info("Fetching restaurant {} with organized menu", restaurantId);

        // Récupérer le restaurant avec ses plats
        RestaurantDTO restaurant = restaurantClient.getRestaurant(restaurantId);

        RestaurantMenuDTO menuDTO = new RestaurantMenuDTO();
        menuDTO.setId(restaurant.getId());
        menuDTO.setNom(restaurant.getNom());
        menuDTO.setAdresse(restaurant.getAdresse());
        menuDTO.setTelephone(restaurant.getTelephone());
        menuDTO.setTypesCuisine(restaurant.getTypesCuisine());
        menuDTO.setHorairesOuverture(restaurant.getHorairesOuverture());
        menuDTO.setDisponible(restaurant.getDisponible());
        menuDTO.setRating(restaurant.getRating());

        // Organiser les plats par catégorie
        if (restaurant.getPlats() != null) {
            Map<String, List<PlatDTO>> menuParCategorie = restaurant.getPlats().stream()
                    .collect(Collectors.groupingBy(
                            plat -> plat.getCategorie() != null ? plat.getCategorie() : "Autres"
                    ));

            menuDTO.setMenuParCategorie(menuParCategorie);
            menuDTO.setNombrePlats(restaurant.getPlats().size());

            // Filtrer les plats disponibles
            List<PlatDTO> platsDisponibles = restaurant.getPlats().stream()
                    .filter(PlatDTO::getDisponible)
                    .collect(Collectors.toList());
            menuDTO.setPlatsDisponibles(platsDisponibles);
        }

        return menuDTO;
    }

    @Override
    public CommandeCompleteDTO creerCommandeComplete(CreateCommandeCompletRequest request) {
        logger.info("Creating complete order for client: {}", request.getClientNom());

        // 1. Valider le restaurant
        RestaurantDTO restaurant = restaurantClient.getRestaurant(request.getRestaurantId());

        if (!restaurant.getDisponible()) {
            throw new RuntimeException("Le restaurant n'est pas disponible");
        }

        // 2. Préparer la requête pour le service commande
        Map<String, Object> commandeRequest = new HashMap<>();
        commandeRequest.put("clientNom", request.getClientNom());
        commandeRequest.put("clientAdresse", request.getClientAdresse());
        commandeRequest.put("clientTelephone", request.getClientTelephone());
        commandeRequest.put("restaurantId", request.getRestaurantId());

        // Convertir les items du panier en lignes de commande
        List<Map<String, Object>> lignes = request.getItems().stream()
                .map(item -> {
                    Map<String, Object> ligne = new HashMap<>();
                    ligne.put("platId", item.getPlatId());
                    ligne.put("quantite", item.getQuantite());
                    return ligne;
                })
                .collect(Collectors.toList());
        commandeRequest.put("lignes", lignes);

        // 3. Créer la commande via le service commande
        CommandeDTO commande = commandeClient.createCommande(commandeRequest);

        // 4. Construire le DTO complet
        CommandeCompleteDTO completeDTO = new CommandeCompleteDTO();
        completeDTO.setId(commande.getId());
        completeDTO.setClientNom(commande.getClientNom());
        completeDTO.setClientAdresse(commande.getClientAdresse());
        completeDTO.setClientTelephone(commande.getClientTelephone());

        // Infos restaurant
        completeDTO.setRestaurantId(restaurant.getId());
        completeDTO.setRestaurantNom(restaurant.getNom());
        completeDTO.setRestaurantAdresse(restaurant.getAdresse());
        completeDTO.setRestaurantTelephone(restaurant.getTelephone());

        // Infos commande
        completeDTO.setMontantTotal(commande.getMontantTotal());
        completeDTO.setStatut(commande.getStatut());
        completeDTO.setDateCommande(commande.getDateCommande());
        completeDTO.setLivreur(commande.getLivreur());
        completeDTO.setLignesCommande(commande.getLignesCommande());

        // Métadonnées
        completeDTO.setTempsEstime("30-45 minutes");
        completeDTO.setPeutAnnuler(true);

        logger.info("Complete order created successfully with id: {}", commande.getId());

        return completeDTO;
    }

    @Override
    public SuiviCommandeDTO getSuiviCommande(Long commandeId) {
        logger.info("Fetching tracking for order: {}", commandeId);

        // Récupérer la commande
        CommandeDTO commande = commandeClient.getCommande(commandeId);

        SuiviCommandeDTO suivi = new SuiviCommandeDTO();
        suivi.setCommandeId(commande.getId());
        suivi.setStatut(commande.getStatut());
        suivi.setStatutLibelle(getStatutLibelle(commande.getStatut()));
        suivi.setDateCommande(commande.getDateCommande());
        suivi.setRestaurantNom(commande.getRestaurantNom());

        // Infos livreur si disponible
        if (commande.getLivreur() != null) {
            suivi.setLivreurNom(commande.getLivreur().getNom());
            suivi.setLivreurTelephone(commande.getLivreur().getTelephone());
            suivi.setLivreurPosition(commande.getLivreur().getPosition());
        }

        // Calculer la progression
        suivi.setPourcentageProgression(calculerProgression(commande.getStatut()));

        // Construire l'historique
        suivi.setHistorique(construireHistorique(commande));

        return suivi;
    }

    @Override
    public List<CommandeCompleteDTO> getHistoriqueClient(String clientNom) {
        logger.info("Fetching order history for client: {}", clientNom);

        List<CommandeDTO> commandes = commandeClient.getCommandesByClient(clientNom);

        return commandes.stream()
                .map(this::convertToCompleteDTO)
                .collect(Collectors.toList());
    }

    /**
     * Convertit un CommandeDTO en CommandeCompleteDTO
     */
    private CommandeCompleteDTO convertToCompleteDTO(CommandeDTO commande) {
        CommandeCompleteDTO dto = new CommandeCompleteDTO();
        dto.setId(commande.getId());
        dto.setClientNom(commande.getClientNom());
        dto.setClientAdresse(commande.getClientAdresse());
        dto.setClientTelephone(commande.getClientTelephone());
        dto.setRestaurantId(commande.getRestaurantId());
        dto.setRestaurantNom(commande.getRestaurantNom());
        dto.setMontantTotal(commande.getMontantTotal());
        dto.setStatut(commande.getStatut());
        dto.setDateCommande(commande.getDateCommande());
        dto.setLivreur(commande.getLivreur());
        dto.setLignesCommande(commande.getLignesCommande());

        // Déterminer si on peut annuler
        dto.setPeutAnnuler("EN_ATTENTE".equals(commande.getStatut()) ||
                "CONFIRMEE".equals(commande.getStatut()));

        return dto;
    }

    /**
     * Retourne le libellé d'un statut
     */
    private String getStatutLibelle(String statut) {
        return switch (statut) {
            case "EN_ATTENTE" -> "En attente de confirmation";
            case "CONFIRMEE" -> "Confirmée - En préparation";
            case "PREPAREE" -> "Prête - En attente du livreur";
            case "EN_LIVRAISON" -> "En cours de livraison";
            case "LIVREE" -> "Livrée";
            case "ANNULEE" -> "Annulée";
            default -> statut;
        };
    }

    /**
     * Calcule le pourcentage de progression
     */
    private Integer calculerProgression(String statut) {
        return switch (statut) {
            case "EN_ATTENTE" -> 20;
            case "CONFIRMEE" -> 40;
            case "PREPAREE" -> 60;
            case "EN_LIVRAISON" -> 80;
            case "LIVREE" -> 100;
            case "ANNULEE" -> 0;
            default -> 0;
        };
    }

    /**
     * Construit l'historique des étapes
     */
    private List<SuiviCommandeDTO.EtapeSuivi> construireHistorique(CommandeDTO commande) {
        List<SuiviCommandeDTO.EtapeSuivi> etapes = new ArrayList<>();

        String currentStatut = commande.getStatut();

        etapes.add(createEtape("EN_ATTENTE", "Commande reçue",
                commande.getDateCommande(), isComplete("EN_ATTENTE", currentStatut)));
        etapes.add(createEtape("CONFIRMEE", "Confirmée par le restaurant",
                null, isComplete("CONFIRMEE", currentStatut)));
        etapes.add(createEtape("PREPAREE", "Préparation terminée",
                null, isComplete("PREPAREE", currentStatut)));
        etapes.add(createEtape("EN_LIVRAISON", "En cours de livraison",
                null, isComplete("EN_LIVRAISON", currentStatut)));
        etapes.add(createEtape("LIVREE", "Livrée",
                null, isComplete("LIVREE", currentStatut)));

        return etapes;
    }

    private SuiviCommandeDTO.EtapeSuivi createEtape(String statut, String libelle,
                                                    LocalDateTime date, Boolean complete) {
        SuiviCommandeDTO.EtapeSuivi etape = new SuiviCommandeDTO.EtapeSuivi();
        etape.setStatut(statut);
        etape.setLibelle(libelle);
        etape.setDate(date);
        etape.setComplete(complete);
        return etape;
    }

    private Boolean isComplete(String etapeStatut, String currentStatut) {
        List<String> ordre = Arrays.asList("EN_ATTENTE", "CONFIRMEE", "PREPAREE",
                "EN_LIVRAISON", "LIVREE");
        int etapeIndex = ordre.indexOf(etapeStatut);
        int currentIndex = ordre.indexOf(currentStatut);
        return currentIndex >= etapeIndex;
    }
}