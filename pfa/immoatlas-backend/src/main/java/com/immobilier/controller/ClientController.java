package com.immobilier.controller;

import com.immobilier.entity.Client;
import com.immobilier.service.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clients")
public class ClientController {

    @Autowired
    private ClientService clientService;

    @GetMapping
    public List<Client> getAll() {
        return clientService.getAll();
    }

    @GetMapping("/{id}")
    public Client getById(@PathVariable Long id) {
        return clientService.getById(id);
    }

    @PostMapping
    public Client creer(@RequestBody Client client) {
        return clientService.creer(client);
    }

    @PutMapping("/{id}")
    public Client modifier(@PathVariable Long id, @RequestBody Client client) {
        return clientService.modifier(id, client);
    }

    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Long id) {
        clientService.supprimer(id);
    }
}