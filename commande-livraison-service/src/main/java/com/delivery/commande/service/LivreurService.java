package com.delivery.commande.service;

import com.delivery.commande.dto.CreateLivreurRequest;
import com.delivery.commande.dto.LivreurDTO;
import com.delivery.commande.dto.UpdateLivreurRequest;

import java.util.List;

/**
 * Interface du service Livreur
 */
public interface LivreurService {

    List<LivreurDTO> getAllLivreurs();

    LivreurDTO getLivreurById(Long id);

    LivreurDTO createLivreur(CreateLivreurRequest request);

    LivreurDTO updateLivreur(Long id, UpdateLivreurRequest request);

    void deleteLivreur(Long id);

    List<LivreurDTO> getAvailableLivreurs();

    LivreurDTO assignRandomAvailableLivreur();

    LivreurDTO toggleDisponibilite(Long id);

    List<LivreurDTO> searchByName(String nom);

    List<LivreurDTO> searchByVehicule(String vehicule);
}