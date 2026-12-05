package com.immobilier.service;

import com.immobilier.entity.Bien;
import com.immobilier.entity.Client;
import com.immobilier.entity.Reservation;
import com.immobilier.entity.Utilisateur;
import com.immobilier.repository.BienRepository;
import com.immobilier.repository.ClientRepository;
import com.immobilier.repository.ReservationRepository;
import com.immobilier.repository.UtilisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReservationService {

    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private BienRepository bienRepository;

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    // Creer une reservation
    public Reservation creer(Long idClient, Long idBien, Long idUtilisateur, Double montant, Integer dureeValidite) {

        Bien bien = bienRepository.findById(idBien)
                .orElseThrow(() -> new RuntimeException("Bien introuvable."));

        // RG5 / RG6 : seul un bien DISPONIBLE peut etre reserve
        if (!bien.getStatut().equals("DISPONIBLE")) {
            throw new RuntimeException("Impossible de reserver ce bien : il est actuellement " + bien.getStatut());
        }

        Client client = clientRepository.findById(idClient)
                .orElseThrow(() -> new RuntimeException("Client introuvable."));

        Utilisateur commercial = utilisateurRepository.findById(idUtilisateur)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable."));

        Reservation reservation = new Reservation();
        reservation.setClient(client);
        reservation.setBien(bien);
        reservation.setCommercial(commercial);
        reservation.setMontantReservation(montant);
        reservation.setDureeValidite(dureeValidite);
        reservation.setStatut("EN_COURS");

        // Le bien passe automatiquement a RESERVE
        bien.setStatut("RESERVE");
        bienRepository.save(bien);

        return reservationRepository.save(reservation);
    }

    public List<Reservation> getAll() {
        return reservationRepository.findAll();
    }

    public Reservation getById(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservation introuvable."));
    }

    // Annuler une reservation : le bien redevient disponible
    public Reservation annuler(Long id) {
        Reservation r = getById(id);
        r.setStatut("ANNULEE");

        Bien bien = r.getBien();
        if (bien.getStatut().equals("RESERVE")) {
            bien.setStatut("DISPONIBLE");
            bienRepository.save(bien);
        }

        return reservationRepository.save(r);
    }

    public Reservation confirmer(Long id) {
        Reservation r = getById(id);
        r.setStatut("CONFIRMEE");
        return reservationRepository.save(r);
    }
}