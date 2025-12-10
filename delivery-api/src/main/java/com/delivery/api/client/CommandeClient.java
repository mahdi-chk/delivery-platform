package com.delivery.api.client;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * Client Feign pour Commande-Livraison Service
 */
@FeignClient(name = "commande-livraison-service")
public interface CommandeClient {

    @PostMapping("/api/commandes")
    @CircuitBreaker(name = "commandeService", fallbackMethod = "createCommandeFallback")
    CommandeDTO createCommande(@RequestBody Map<String, Object> request);

    @GetMapping("/api/commandes/{id}")
    @CircuitBreaker(name = "commandeService", fallbackMethod = "getCommandeFallback")
    CommandeDTO getCommande(@PathVariable("id") Long id);

    @GetMapping("/api/commandes/client/{nom}")
    @CircuitBreaker(name = "commandeService", fallbackMethod = "getCommandesByClientFallback")
    List<CommandeDTO> getCommandesByClient(@PathVariable("nom") String nom);

    @GetMapping("/api/commandes/recentes")
    @CircuitBreaker(name = "commandeService", fallbackMethod = "getRecentCommandesFallback")
    Map<String, Object> getRecentCommandes();

    // Fallback methods
    default CommandeDTO createCommandeFallback(Map<String, Object> request, Exception ex) {
        throw new RuntimeException("Service de commande indisponible. Veuillez réessayer.");
    }

    default CommandeDTO getCommandeFallback(Long id, Exception ex) {
        CommandeDTO fallback = new CommandeDTO();
        fallback.setId(id);
        fallback.setStatut("INDISPONIBLE");
        return fallback;
    }

    default List<CommandeDTO> getCommandesByClientFallback(String nom, Exception ex) {
        return Collections.emptyList();
    }

    default Map<String, Object> getRecentCommandesFallback(Exception ex) {
        return Map.of("commandes", Collections.emptyList(), "total", 0);
    }
}