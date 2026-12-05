
package com.immobilier.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "projet")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Projet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idProjet;

    private String nom;
    private String description;
    private String adresse;
    private String ville;
    private LocalDate dateDebut;
    private LocalDate dateLivraison;
    private String statut = "EN_COURS";

    @ManyToOne
    @JoinColumn(name = "id_utilisateur")
    private Utilisateur gestionnaire;
}