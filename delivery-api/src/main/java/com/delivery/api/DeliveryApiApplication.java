package com.delivery.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class DeliveryApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(DeliveryApiApplication.class, args);
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║   Delivery API Started                       ║");
        System.out.println("║   Port: 8083                                 ║");
        System.out.println("║   Aggregation & Orchestration Enabled        ║");
        System.out.println("╚══════════════════════════════════════════════╝");
    }
}