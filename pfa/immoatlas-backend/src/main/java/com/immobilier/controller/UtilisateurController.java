package com.immobilier.controller;

import com.immobilier.entity.Utilisateur;
import com.immobilier.service.UtilisateurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/utilisateurs")
public class UtilisateurController {

    @Autowired
    private UtilisateurService utilisateurService;

    // GET http://localhost:8080/api/utilisateurs
    @GetMapping
    public List<Utilisateur> getAll() {
        return utilisateurService.getAll();
    }

    // GET http://localhost:8080/api/utilisateurs/1
    @GetMapping("/{id}")
    public Utilisateur getById(@PathVariable Long id) {
        return utilisateurService.getById(id);
    }

    // POST http://localhost:8080/api/utilisateurs
    @PostMapping
    public Utilisateur creer(@RequestBody Utilisateur utilisateur) {
        return utilisateurService.creer(utilisateur);
    }

    // PUT http://localhost:8080/api/utilisateurs/1/desactiver
    @PutMapping("/{id}/desactiver")
    public void desactiver(@PathVariable Long id) {
        utilisateurService.desactiver(id);
    }
}