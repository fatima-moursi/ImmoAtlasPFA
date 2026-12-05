package com.immobilier.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "client")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idClient;

    private String nom;
    private String prenom;
    private String cin;
    private String telephone;
    private String email;
    private String adresse;
    private LocalDate dateCreation = LocalDate.now();
    private Boolean statut = true;

    @ManyToOne
    @JoinColumn(name = "id_utilisateur")
    private Utilisateur commercial;
}