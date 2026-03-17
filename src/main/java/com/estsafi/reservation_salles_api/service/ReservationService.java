package com.estsafi.reservation_salles_api.service;

import com.estsafi.reservation_salles_api.dto.ReservationRequest;
import com.estsafi.reservation_salles_api.model.Reservation;
import com.estsafi.reservation_salles_api.model.Salle;
import com.estsafi.reservation_salles_api.repository.ReservationRepository;
import com.estsafi.reservation_salles_api.repository.SalleRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final SalleRepository salleRepository;

    public ReservationService(ReservationRepository reservationRepository, SalleRepository salleRepository) {
        this.reservationRepository = reservationRepository;
        this.salleRepository = salleRepository;
    }

    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    public Reservation addReservation(ReservationRequest request) {
        Salle salle = salleRepository.findById(request.getSalleId())
                .orElseThrow(() -> new RuntimeException("Salle introuvable."));

        if (!request.getHeureFin().isAfter(request.getHeureDebut())) {
            throw new RuntimeException("L'heure de fin doit etre apres l'heure de debut.");
        }

        List<Reservation> reservationsExistantes = reservationRepository.findBySalleAndDate(salle, request.getDate());

        for (Reservation reservationExistante : reservationsExistantes) {
            boolean chevauchement =
                    request.getHeureDebut().isBefore(reservationExistante.getHeureFin()) &&
                            request.getHeureFin().isAfter(reservationExistante.getHeureDebut());

            if (chevauchement) {
                throw new RuntimeException("Cette salle est deja reservee pour ce creneau.");
            }
        }

        Reservation reservation = new Reservation();
        reservation.setNomResponsable(request.getNomResponsable());
        reservation.setDate(request.getDate());
        reservation.setHeureDebut(request.getHeureDebut());
        reservation.setHeureFin(request.getHeureFin());
        reservation.setSalle(salle);

        return reservationRepository.save(reservation);
    }

    public List<Salle> getSallesDisponibles(LocalDate date, LocalTime heureDebut, LocalTime heureFin) {
        List<Salle> toutesLesSalles = salleRepository.findAll();
        List<Salle> sallesDisponibles = new ArrayList<>();

        for (Salle salle : toutesLesSalles) {
            List<Reservation> reservations = reservationRepository.findBySalleAndDate(salle, date);

            boolean occupee = false;

            for (Reservation reservation : reservations) {
                boolean chevauchement =
                        heureDebut.isBefore(reservation.getHeureFin()) &&
                                heureFin.isAfter(reservation.getHeureDebut());

                if (chevauchement) {
                    occupee = true;
                    break;
                }
            }

            if (!occupee) {
                sallesDisponibles.add(salle);
            }
        }

        return sallesDisponibles;
    }
}