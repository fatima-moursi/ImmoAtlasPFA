package com.immobilier.service;

import com.immobilier.entity.Projet;
import com.immobilier.repository.ProjetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjetService {

    @Autowired
    private ProjetRepository projetRepository;

    public Projet creer(Projet projet) {
        return projetRepository.save(projet);
    }

    public List<Projet> getAll() {
        return projetRepository.findAll();
    }

    public Projet getById(Long id) {
        return projetRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Projet introuvable avec id : " + id));
    }

    public Projet modifier(Long id, Projet nouveauProjet) {
        Projet p = getById(id);
        p.setNom(nouveauProjet.getNom());
        p.setDescription(nouveauProjet.getDescription());
        p.setAdresse(nouveauProjet.getAdresse());
        p.setVille(nouveauProjet.getVille());
        p.setDateDebut(nouveauProjet.getDateDebut());
        p.setDateLivraison(nouveauProjet.getDateLivraison());
        p.setStatut(nouveauProjet.getStatut());
        return projetRepository.save(p);
    }

    public void supprimer(Long id) {
        projetRepository.deleteById(id);
    }
}