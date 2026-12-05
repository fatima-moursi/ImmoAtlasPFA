package com.immobilier.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "vente")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Vente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idVente;

    private String reference;
    private LocalDate dateVente = LocalDate.now();
    private Double prixVente;
    private String statut = "EN_COURS";
    private String modePaiement;

    @OneToOne
    @JoinColumn(name = "id_bien")
    private Bien bien;

    @ManyToOne
    @JoinColumn(name = "id_utilisateur")
    private Utilisateur commercial;

    @ManyToMany
    @JoinTable(
        name = "realiser",
        joinColumns = @JoinColumn(name = "id_vente"),
        inverseJoinColumns = @JoinColumn(name = "id_client")
    )
    private Set<Client> clients = new HashSet<>();
}