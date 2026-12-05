package com.immobilier.controller;

import com.immobilier.entity.Projet;
import com.immobilier.service.ProjetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projets")
public class ProjetController {

    @Autowired
    private ProjetService projetService;

    @GetMapping
    public List<Projet> getAll() {
        return projetService.getAll();
    }

    @GetMapping("/{id}")
    public Projet getById(@PathVariable Long id) {
        return projetService.getById(id);
    }

    @PostMapping
    public Projet creer(@RequestBody Projet projet) {
        return projetService.creer(projet);
    }

    @PutMapping("/{id}")
    public Projet modifier(@PathVariable Long id, @RequestBody Projet projet) {
        return projetService.modifier(id, projet);
    }

    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Long id) {
        projetService.supprimer(id);
    }
}