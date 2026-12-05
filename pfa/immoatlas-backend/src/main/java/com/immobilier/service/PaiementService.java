package com.immobilier.service;

import com.immobilier.entity.Paiement;
import com.immobilier.entity.Vente;
import com.immobilier.repository.PaiementRepository;
import com.immobilier.repository.VenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaiementService {

    @Autowired
    private PaiementRepository paiementRepository;

    @Autowired
    private VenteRepository venteRepository;

    // Creer un paiement
    public Paiement creer(Long idVente, Double montant, String modePaiement, String reference) {

        Vente vente = venteRepository.findById(idVente)
                .orElseThrow(() -> new RuntimeException("Vente introuvable."));

        // RG9 : le total des paiements ne doit pas depasser le prix de vente
        List<Paiement> paiementsExistants = paiementRepository.findByVenteIdVente(idVente);
        double dejaPaye = 0.0;
        for (Paiement p : paiementsExistants) {
            dejaPaye += p.getMontant();
        }

        double nouveauTotal = dejaPaye + montant;

        if (nouveauTotal > vente.getPrixVente()) {
            double restant = vente.getPrixVente() - dejaPaye;
            throw new RuntimeException(
                "Paiement refuse : le montant restant a payer est de " + restant
                + ", vous essayez d'enregistrer " + montant
            );
        }

        Paiement paiement = new Paiement();
        paiement.setVente(vente);
        paiement.setMontant(montant);
        paiement.setModePaiement(modePaiement);
        paiement.setReference(reference);
        paiement.setStatut("VALIDE");

        return paiementRepository.save(paiement);
    }

    public List<Paiement> getByVente(Long idVente) {
        return paiementRepository.findByVenteIdVente(idVente);
    }

    public List<Paiement> getAll() {
        return paiementRepository.findAll();
    }
}