package com.estsafi.reservation_salles_api.controller;

import com.estsafi.reservation_salles_api.dto.ReservationRequest;
import com.estsafi.reservation_salles_api.model.Reservation;
import com.estsafi.reservation_salles_api.model.Salle;
import com.estsafi.reservation_salles_api.service.ReservationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@RestController
@RequestMapping("/reservations")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @GetMapping
    public List<Reservation> getAllReservations() {
        return reservationService.getAllReservations();
    }

    @PostMapping
    public ResponseEntity<?> addReservation(@RequestBody ReservationRequest request) {
        try {
            Reservation reservation = reservationService.addReservation(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(reservation);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/disponibles")
    public ResponseEntity<List<Salle>> getSallesDisponibles(
            @RequestParam LocalDate date,
            @RequestParam LocalTime heureDebut,
            @RequestParam LocalTime heureFin
    ) {
        List<Salle> salles = reservationService.getSallesDisponibles(date, heureDebut, heureFin);
        return ResponseEntity.ok(salles);
    }
}