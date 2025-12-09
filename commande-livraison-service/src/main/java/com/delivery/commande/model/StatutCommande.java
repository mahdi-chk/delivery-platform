package com.delivery.commande.model;

/**
 * Enum représentant les différents statuts d'une commande
 */
public enum StatutCommande {
    EN_ATTENTE("En attente"),
    CONFIRMEE("Confirmée"),
    PREPAREE("Préparée"),
    EN_LIVRAISON("En livraison"),
    LIVREE("Livrée"),
    ANNULEE("Annulée");

    private final String libelle;

    StatutCommande(String libelle) {
        this.libelle = libelle;
    }

    public String getLibelle() {
        return libelle;
    }
}