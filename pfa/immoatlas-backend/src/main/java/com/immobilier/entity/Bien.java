package com.immobilier.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "bien")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Bien {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idBien;

    private String reference;
    private String type;
    private Double surface;
    private Integer etage;
    private Double prix;
    private String description;
    private String statut = "DISPONIBLE";

    @ManyToOne
    @JoinColumn(name = "id_projet")
    private Projet projet;
}