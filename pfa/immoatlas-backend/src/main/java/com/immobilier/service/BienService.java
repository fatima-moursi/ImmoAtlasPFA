package com.immobilier.service;

import com.immobilier.entity.Bien;
import com.immobilier.repository.BienRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BienService {

    @Autowired
    private BienRepository bienRepository;

    public Bien creer(Bien bien) {
        if (bienRepository.existsByReference(bien.getReference())) {
            throw new RuntimeException("Un bien avec cette reference existe deja.");
        }
        // RG5 : un nouveau bien est toujours DISPONIBLE au depart
        bien.setStatut("DISPONIBLE");
        return bienRepository.save(bien);
    }

    public List<Bien> getAll() {
        return bienRepository.findAll();
    }

    public List<Bien> getByStatut(String statut) {
        return bienRepository.findByStatut(statut);
    }

    public Bien getById(Long id) {
        return bienRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bien introuvable avec id : " + id));
    }

    public Bien modifier(Long id, Bien nouveauBien) {
        Bien b = getById(id);

        // RG6 : un bien deja vendu ne peut plus etre modifie
        if (b.getStatut().equals("VENDU")) {
            throw new RuntimeException("Impossible de modifier un bien deja vendu.");
        }

        b.setType(nouveauBien.getType());
        b.setSurface(nouveauBien.getSurface());
        b.setEtage(nouveauBien.getEtage());
        b.setPrix(nouveauBien.getPrix());
        b.setDescription(nouveauBien.getDescription());
        return bienRepository.save(b);
    }

    public void supprimer(Long id) {
        Bien b = getById(id);
        if (!b.getStatut().equals("DISPONIBLE")) {
            throw new RuntimeException("Seul un bien disponible peut etre supprime.");
        }
        bienRepository.deleteById(id);
    }
}