package com.delivery.commande.service;

import com.delivery.commande.dto.CreateLivreurRequest;
import com.delivery.commande.dto.LivreurDTO;
import com.delivery.commande.dto.UpdateLivreurRequest;
import com.delivery.commande.exception.BadRequestException;
import com.delivery.commande.exception.ResourceNotFoundException;
import com.delivery.commande.mapper.LivreurMapper;
import com.delivery.commande.model.Livreur;
import com.delivery.commande.repository.LivreurRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Implémentation du service Livreur
 */
@Service
@Transactional
public class LivreurServiceImpl implements LivreurService {

    private static final Logger logger = LoggerFactory.getLogger(LivreurServiceImpl.class);

    private final LivreurRepository livreurRepository;
    private final LivreurMapper livreurMapper;

    public LivreurServiceImpl(LivreurRepository livreurRepository,
                              LivreurMapper livreurMapper) {
        this.livreurRepository = livreurRepository;
        this.livreurMapper = livreurMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<LivreurDTO> getAllLivreurs() {
        logger.info("Fetching all livreurs");
        return livreurRepository.findAll().stream()
                .map(livreurMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public LivreurDTO getLivreurById(Long id) {
        logger.info("Fetching livreur with id: {}", id);
        Livreur livreur = livreurRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Livreur", "id", id));
        return livreurMapper.toDTO(livreur);
    }

    @Override
    public LivreurDTO createLivreur(CreateLivreurRequest request) {
        logger.info("Creating new livreur: {}", request.getNom());

        Livreur livreur = livreurMapper.toEntity(request);
        Livreur savedLivreur = livreurRepository.save(livreur);

        logger.info("Livreur created successfully with id: {}", savedLivreur.getId());
        return livreurMapper.toDTO(savedLivreur);
    }

    @Override
    public LivreurDTO updateLivreur(Long id, UpdateLivreurRequest request) {
        logger.info("Updating livreur with id: {}", id);

        Livreur livreur = livreurRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Livreur", "id", id));

        livreurMapper.updateEntityFromDTO(request, livreur);
        Livreur updatedLivreur = livreurRepository.save(livreur);

        logger.info("Livreur updated successfully with id: {}", id);
        return livreurMapper.toDTO(updatedLivreur);
    }

    @Override
    public void deleteLivreur(Long id) {
        logger.info("Deleting livreur with id: {}", id);

        Livreur livreur = livreurRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Livreur", "id", id));

        livreurRepository.delete(livreur);
        logger.info("Livreur deleted successfully with id: {}", id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LivreurDTO> getAvailableLivreurs() {
        logger.info("Fetching available livreurs");
        return livreurRepository.findByDisponibleTrue().stream()
                .map(livreurMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public LivreurDTO assignRandomAvailableLivreur() {
        logger.info("Assigning random available livreur");

        Livreur livreur = livreurRepository.findRandomAvailableLivreur()
                .orElseThrow(() -> new BadRequestException(
                        "Aucun livreur disponible pour le moment"));

        logger.info("Random livreur assigned: {}", livreur.getNom());
        return livreurMapper.toDTO(livreur);
    }

    @Override
    public LivreurDTO toggleDisponibilite(Long id) {
        logger.info("Toggling disponibilite for livreur with id: {}", id);

        Livreur livreur = livreurRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Livreur", "id", id));

        livreur.setDisponible(!livreur.getDisponible());
        Livreur updatedLivreur = livreurRepository.save(livreur);

        logger.info("Livreur disponibilite toggled: {}", updatedLivreur.getDisponible());
        return livreurMapper.toDTO(updatedLivreur);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LivreurDTO> searchByName(String nom) {
        logger.info("Searching livreurs by name: {}", nom);
        return livreurRepository.findByNomContainingIgnoreCase(nom).stream()
                .map(livreurMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<LivreurDTO> searchByVehicule(String vehicule) {
        logger.info("Searching livreurs by vehicule: {}", vehicule);
        return livreurRepository.findByVehiculeIgnoreCase(vehicule).stream()
                .map(livreurMapper::toDTO)
                .collect(Collectors.toList());
    }
}