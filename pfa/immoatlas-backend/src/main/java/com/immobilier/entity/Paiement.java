package com.immobilier.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "paiement")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Paiement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPaiement;

    private LocalDate datePaiement = LocalDate.now();
    private Double montant;
    private String modePaiement;
    private String reference;
    private String statut = "VALIDE";
    private String observation;

    @ManyToOne
    @JoinColumn(name = "id_vente")
    private Vente vente;
}
