package com.estsafi.reservation_salles_api.repository;

import com.estsafi.reservation_salles_api.model.Salle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SalleRepository extends JpaRepository<Salle, Long> {
    Optional<Salle> findByNom(String nom);
}