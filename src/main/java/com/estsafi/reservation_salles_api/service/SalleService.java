package com.estsafi.reservation_salles_api.service;

import com.estsafi.reservation_salles_api.model.Salle;
import com.estsafi.reservation_salles_api.repository.SalleRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SalleService {

    private final SalleRepository salleRepository;

    public SalleService(SalleRepository salleRepository) {
        this.salleRepository = salleRepository;
    }

    public List<Salle> getAllSalles() {
        return salleRepository.findAll();
    }

    public Optional<Salle> getSalleById(Long id) {
        return salleRepository.findById(id);
    }

    public Salle addSalle(Salle salle) {
        Optional<Salle> salleExistante = salleRepository.findByNom(salle.getNom());

        if (salleExistante.isPresent()) {
            throw new RuntimeException("Une salle avec ce nom existe deja.");
        }

        return salleRepository.save(salle);
    }
}