package com.immobilier.config;

import com.immobilier.entity.Role;
import com.immobilier.entity.Utilisateur;
import com.immobilier.repository.UtilisateurRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        // Si aucun utilisateur n'existe, on cree un admin par defaut
        if (utilisateurRepository.count() == 0) {
            Utilisateur admin = new Utilisateur();
            admin.setNom("Administrateur");
            admin.setPrenom("IMMO ATLAS");
            admin.setEmail("admin@immoatlas.ma");
            admin.setMotDePasse(passwordEncoder.encode("admin123"));
            admin.setRole(Role.ADMIN);
            admin.setStatut(true);
            utilisateurRepository.save(admin);

            System.out.println("=================================");
            System.out.println("Compte admin cree :");
            System.out.println("email : admin@immoatlas.ma");
            System.out.println("mot de passe : admin123");
            System.out.println("=================================");
        }
    }
}