


package com.immobilier.service;

import com.immobilier.entity.Utilisateur;
import com.immobilier.repository.UtilisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UtilisateurService {

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Ajouter un utilisateur
    public Utilisateur creer(Utilisateur utilisateur) {
        if (utilisateurRepository.existsByEmail(utilisateur.getEmail())) {
            throw new RuntimeException("Un utilisateur avec cet email existe deja.");
        }
        // On chiffre le mot de passe avant de l'enregistrer (securite)
        utilisateur.setMotDePasse(passwordEncoder.encode(utilisateur.getMotDePasse()));
        return utilisateurRepository.save(utilisateur);
    }

    // Lister tous les utilisateurs
    public List<Utilisateur> getAll() {
        return utilisateurRepository.findAll();
    }

    // Trouver un utilisateur par son id
    public Utilisateur getById(Long id) {
        return utilisateurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable avec id : " + id));
    }

    // RG12 : desactiver un utilisateur (au lieu de le supprimer)
    public void desactiver(Long id) {
        Utilisateur u = getById(id);
        u.setStatut(false);
        utilisateurRepository.save(u);
    }
}