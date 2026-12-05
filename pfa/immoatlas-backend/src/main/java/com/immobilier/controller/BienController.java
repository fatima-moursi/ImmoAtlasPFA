package com.immobilier.controller;

import com.immobilier.entity.Bien;
import com.immobilier.service.BienService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/biens")
public class BienController {

    @Autowired
    private BienService bienService;

    @GetMapping
    public List<Bien> getAll() {
        return bienService.getAll();
    }

    @GetMapping("/statut/{statut}")
    public List<Bien> getByStatut(@PathVariable String statut) {
        return bienService.getByStatut(statut);
    }

    @GetMapping("/{id}")
    public Bien getById(@PathVariable Long id) {
        return bienService.getById(id);
    }

    @PostMapping
    public Bien creer(@RequestBody Bien bien) {
        return bienService.creer(bien);
    }

    @PutMapping("/{id}")
    public Bien modifier(@PathVariable Long id, @RequestBody Bien bien) {
        return bienService.modifier(id, bien);
    }

    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Long id) {
        bienService.supprimer(id);
    }
}