package com.delivery.commande.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration métier pour le service Commande
 *
 * ⚠️ OBLIGATOIRE: Variable mes-config-ms.commandes-last
 * Définie dans le Config Server (commande-livraison-service.properties)
 */
@Configuration
@ConfigurationProperties(prefix = "mes-config-ms")
@Data
public class CommandeConfig {

    /**
     * Nombre de jours pour afficher les dernières commandes
     * Valeur par défaut: 10
     */
    private int commandesLast = 10;
}