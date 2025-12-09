package com.delivery.commande;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;


@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class CommandeLivraisonServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CommandeLivraisonServiceApplication.class, args);
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║   Commande-Livraison Service Started         ║");
        System.out.println("║   Port: 8082                                 ║");
        System.out.println("║   OpenFeign: Enabled                         ║");
        System.out.println("║   Circuit Breaker: Enabled                   ║");
        System.out.println("╚══════════════════════════════════════════════╝");
    }
}