package com.estsafi.reservation_salles_api.controller;

import com.estsafi.reservation_salles_api.model.Salle;
import com.estsafi.reservation_salles_api.service.SalleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/salles")
public class SalleController {

    private final SalleService salleService;

    public SalleController(SalleService salleService) {
        this.salleService = salleService;
    }

    @GetMapping
    public List<Salle> getAllSalles() {
        return salleService.getAllSalles();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getSalleById(@PathVariable Long id) {
        return salleService.getSalleById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).body("Salle introuvable."));
    }

    @PostMapping
    public ResponseEntity<?> addSalle(@RequestBody Salle salle) {
        try {
            Salle nouvelleSalle = salleService.addSalle(salle);
            return ResponseEntity.status(HttpStatus.CREATED).body(nouvelleSalle);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}