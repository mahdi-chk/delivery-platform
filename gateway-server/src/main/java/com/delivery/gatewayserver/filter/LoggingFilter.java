package com.delivery.gatewayserver.filter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

/**
 * Global filter pour logger toutes les requêtes passant par le Gateway
 */
@Component
public class LoggingFilter implements GlobalFilter, Ordered {

    private static final Logger logger = LoggerFactory.getLogger(LoggingFilter.class);

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        // Log de la requête entrante
        logger.info("===============================================");
        logger.info("Incoming Request at: {}", LocalDateTime.now());
        logger.info("Request Path: {}", exchange.getRequest().getPath());
        logger.info("Request Method: {}", exchange.getRequest().getMethod());
        logger.info("Request URI: {}", exchange.getRequest().getURI());
        logger.info("Request Headers: {}", exchange.getRequest().getHeaders());
        logger.info("===============================================");

        // Continuer la chaîne de filtres et logger la réponse
        return chain.filter(exchange).then(Mono.fromRunnable(() -> {
            logger.info("===============================================");
            logger.info("Outgoing Response at: {}", LocalDateTime.now());
            logger.info("Response Status Code: {}", exchange.getResponse().getStatusCode());
            logger.info("Response Headers: {}", exchange.getResponse().getHeaders());
            logger.info("===============================================");
        }));
    }

    @Override
    public int getOrder() {
        // Priorité la plus haute pour être exécuté en premier
        return Ordered.HIGHEST_PRECEDENCE;
    }
}