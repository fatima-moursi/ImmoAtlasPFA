package com.immobilier.controller;

import com.immobilier.entity.Paiement;
import com.immobilier.service.PaiementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/paiements")
public class PaiementController {

    @Autowired
    private PaiementService paiementService;

    @GetMapping
    public List<Paiement> getAll() {
        return paiementService.getAll();
    }

    @GetMapping("/vente/{idVente}")
    public List<Paiement> getByVente(@PathVariable Long idVente) {
        return paiementService.getByVente(idVente);
    }

    @PostMapping
    public Paiement creer(@RequestBody Map<String, Object> data) {
        Long idVente = Long.valueOf(data.get("idVente").toString());
        Double montant = Double.valueOf(data.get("montant").toString());
        String modePaiement = (String) data.get("modePaiement");
        String reference = (String) data.get("reference");

        return paiementService.creer(idVente, montant, modePaiement, reference);
    }
}