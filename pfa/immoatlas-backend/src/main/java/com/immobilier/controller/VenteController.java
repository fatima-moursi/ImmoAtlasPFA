package com.immobilier.controller;

import com.immobilier.entity.Vente;
import com.immobilier.service.VenteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/ventes")
public class VenteController {

    @Autowired
    private VenteService venteService;

    @GetMapping
    public List<Vente> getAll() {
        return venteService.getAll();
    }

    @GetMapping("/{id}")
    public Vente getById(@PathVariable Long id) {
        return venteService.getById(id);
    }

    @PostMapping
    public Vente creer(@RequestBody Map<String, Object> data) {
        Long idBien = Long.valueOf(data.get("idBien").toString());
        Double prixVente = Double.valueOf(data.get("prixVente").toString());
        String modePaiement = (String) data.get("modePaiement");
        Long idUtilisateur = Long.valueOf(data.get("idUtilisateur").toString());

        List<?> idsClientsRaw = (List<?>) data.get("idsClients");
        List<Long> idsClients = idsClientsRaw.stream()
                .map(x -> Long.valueOf(x.toString()))
                .collect(Collectors.toList());

        return venteService.creer(idBien, idsClients, idUtilisateur, prixVente, modePaiement);
    }

    @PutMapping("/{id}/valider")
    public Vente valider(@PathVariable Long id) {
        return venteService.valider(id);
    }

    @PutMapping("/{id}/annuler")
    public Vente annuler(@PathVariable Long id) {
        return venteService.annuler(id);
    }
}