package com.immobilier.service;

import com.immobilier.entity.Bien;
import com.immobilier.entity.Client;
import com.immobilier.entity.Utilisateur;
import com.immobilier.entity.Vente;
import com.immobilier.repository.BienRepository;
import com.immobilier.repository.ClientRepository;
import com.immobilier.repository.UtilisateurRepository;
import com.immobilier.repository.VenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class VenteService {

    @Autowired
    private VenteRepository venteRepository;

    @Autowired
    private BienRepository bienRepository;

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    // Creer une vente
    public Vente creer(Long idBien, List<Long> idsClients, Long idUtilisateur, Double prixVente, String modePaiement) {

        Bien bien = bienRepository.findById(idBien)
                .orElseThrow(() -> new RuntimeException("Bien introuvable."));

        // RG6 : un bien deja vendu ne peut pas etre vendu une deuxieme fois
        if (bien.getStatut().equals("VENDU")) {
            throw new RuntimeException("Ce bien est deja vendu.");
        }

        if (idsClients == null || idsClients.isEmpty()) {
            throw new RuntimeException("Une vente doit avoir au moins un client.");
        }

        Set<Client> clients = new HashSet<>();
        for (Long idClient : idsClients) {
            Client c = clientRepository.findById(idClient)
                    .orElseThrow(() -> new RuntimeException("Client introuvable : " + idClient));
            clients.add(c);
        }

        Utilisateur commercial = utilisateurRepository.findById(idUtilisateur)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable."));

        Vente vente = new Vente();
        vente.setReference("V-" + System.currentTimeMillis());
        vente.setBien(bien);
        vente.setClients(clients);
        vente.setCommercial(commercial);
        vente.setPrixVente(prixVente);
        vente.setModePaiement(modePaiement);
        vente.setStatut("EN_COURS");

        return venteRepository.save(vente);
    }

    public List<Vente> getAll() {
        return venteRepository.findAll();
    }

    public Vente getById(Long id) {
        return venteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vente introuvable."));
    }

    // RG11 : quand la vente est validee, le bien passe automatiquement a VENDU
    public Vente valider(Long id) {
        Vente vente = getById(id);
        vente.setStatut("VALIDEE");

        Bien bien = vente.getBien();
        bien.setStatut("VENDU");
        bienRepository.save(bien);

        return venteRepository.save(vente);
    }

    public Vente annuler(Long id) {
        Vente vente = getById(id);
        vente.setStatut("ANNULEE");

        Bien bien = vente.getBien();
        if (bien.getStatut().equals("VENDU")) {
            bien.setStatut("DISPONIBLE");
            bienRepository.save(bien);
        }

        return venteRepository.save(vente);
    }
}