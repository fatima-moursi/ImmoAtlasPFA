package com.immobilier.service;

import com.immobilier.entity.Client;
import com.immobilier.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientService {

    @Autowired
    private ClientRepository clientRepository;

  public Client creer(Client client) {
    if (clientRepository.existsByCin(client.getCin())) {
        throw new RuntimeException("Un client avec ce CIN existe deja.");
    }
    if (client.getStatut() == null) { 
        client.setStatut(true); 
    }
    return clientRepository.save(client);
}

    public List<Client> getAll() {
        return clientRepository.findAll();
    }

    public Client getById(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client introuvable avec id : " + id));
    }

    public Client modifier(Long id, Client nouveauClient) {
        Client c = getById(id);
        c.setNom(nouveauClient.getNom());
        c.setPrenom(nouveauClient.getPrenom());
        c.setTelephone(nouveauClient.getTelephone());
        c.setEmail(nouveauClient.getEmail());
        c.setAdresse(nouveauClient.getAdresse());
        return clientRepository.save(c);
    }

    public void supprimer(Long id) {
        clientRepository.deleteById(id);
    }
}