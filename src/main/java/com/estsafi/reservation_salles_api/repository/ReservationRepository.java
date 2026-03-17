package com.estsafi.reservation_salles_api.repository;

import com.estsafi.reservation_salles_api.model.Reservation;
import com.estsafi.reservation_salles_api.model.Salle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findBySalleAndDate(Salle salle, LocalDate date);
}