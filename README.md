# 🚚 Delivery Platform

## 📌 Description

**Delivery Platform** est une application de livraison basée sur une **architecture microservices**, conçue pour gérer les commandes, les restaurants et la livraison via des services indépendants et communicants.

Le projet utilise les concepts clés de **Spring Boot** et **Spring Cloud** :

* Découverte de services (Eureka)
* API Gateway
* Configuration centralisée
* Communication entre microservices

Ce projet est idéal pour un **TP académique**, un **PFE**, ou pour apprendre les **microservices Java**.

---

## 🧱 Architecture Globale

L’architecture suit le modèle suivant :

```
Client (Web / Frontend)
        ↓
   API Gateway
        ↓
Service Registry (Eureka)
        ↓
Microservices indépendants
```

### 🔧 Microservices inclus

| Service                        | Rôle                                     |
| ------------------------------ | ---------------------------------------- |
| **eureka-server**              | Registre de services (Service Discovery) |
| **gateway-server**             | Point d’entrée unique (API Gateway)      |
| **delivery-api**               | API principale du système                |
| **restaurant-service**         | Gestion des restaurants                  |
| **commande-livraison-service** | Gestion des commandes et livraisons      |

---

## 📂 Structure du Projet

```
delivery-platform/
│
├── eureka-server/
├── gateway-server/
├── delivery-api/
├── restaurant-service/
├── commande-livraison-service/
├── frontend/ 
└── README.md
```

Chaque dossier représente un **microservice Spring Boot indépendant**.

---

## ⚙️ Technologies Utilisées

* **Java 17+**
* **Spring Boot**
* **Spring Cloud (Eureka, Gateway, Config)**
* **Maven**
* **REST API**
* **JavaScript (Frontend)**

---

## 🔐 Configuration Centralisée

Les fichiers de configuration sont stockés dans un dépôt séparé :

👉 **delivery-platform-config**

Il contient :

* `application.properties`
* `eureka-server.properties`
* `gateway-server.properties`
* `restaurant-service.properties`
* `commande-livraison-service.properties`
* `delivery-api.properties`

Ces fichiers sont utilisés par un **Spring Cloud Config Server**.

---

## ▶️ Démarrage du Projet

### 1️⃣ Prérequis

* Java 17 ou plus
* Maven
* Git

### 2️⃣ Cloner les projets

```bash
git clone https://github.com/mahdi-chk/delivery-platform.git
git clone https://github.com/mahdi-chk/delivery-platform-config.git
```

### 3️⃣ Ordre de lancement

1. **Config Server** 
2. **Eureka Server**
3. **Gateway Server**
4. **Microservices** :

   * delivery-api
   * restaurant-service
   * commande-livraison-service

---

## 🌐 Accès aux Services

| Service          | URL                     |
| ---------------- | ----------------------- |
| Eureka Dashboard | `http://localhost:8761` |
| API Gateway      | `http://localhost:8080` |

---

## 📘 Concepts Clés Utilisés

* **Microservices** : séparation logique des responsabilités
* **Eureka** : découverte automatique des services
* **API Gateway** : routage et sécurité
* **Configuration centralisée** : gestion simplifiée des paramètres
* **RESTful APIs**

---

## 🎯 Objectifs du Projet

* Comprendre l’architecture microservices
* Appliquer Spring Cloud dans un cas réel
* Développer une plateforme scalable
* Mettre en pratique les bonnes pratiques backend

---

## 👨‍💻 Auteur

* **ElMahdi Chakouch**
* **Younes Sadoq**
* **Hamza Benaghmouch**

---

## 📄 Licence

Ce projet est à but **éducatif**.

---

⭐ *N’hésitez pas à mettre une étoile si ce projet vous aide !*
