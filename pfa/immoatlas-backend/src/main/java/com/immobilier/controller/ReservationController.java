package com.immobilier.controller;

import com.immobilier.entity.Reservation;
import com.immobilier.service.ReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    @Autowired
    private ReservationService reservationService;

    @GetMapping
    public List<Reservation> getAll() {
        return reservationService.getAll();
    }

    @GetMapping("/{id}")
    public Reservation getById(@PathVariable Long id) {
        return reservationService.getById(id);
    }

    // On recoit un "objet" JSON avec toutes les infos necessaires
    @PostMapping
    public Reservation creer(@RequestBody Map<String, Object> data) {
        Long idClient = Long.valueOf(data.get("idClient").toString());
        Long idBien = Long.valueOf(data.get("idBien").toString());
        Long idUtilisateur = Long.valueOf(data.get("idUtilisateur").toString());
        Double montant = data.get("montantReservation") != null
                ? Double.valueOf(data.get("montantReservation").toString()) : null;
        Integer duree = data.get("dureeValidite") != null
                ? Integer.valueOf(data.get("dureeValidite").toString()) : null;

        return reservationService.creer(idClient, idBien, idUtilisateur, montant, duree);
    }

    @PutMapping("/{id}/confirmer")
    public Reservation confirmer(@PathVariable Long id) {
        return reservationService.confirmer(id);
    }

    @PutMapping("/{id}/annuler")
    public Reservation annuler(@PathVariable Long id) {
        return reservationService.annuler(id);
    }
}