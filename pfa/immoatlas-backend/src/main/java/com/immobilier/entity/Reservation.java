package com.immobilier.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "reservation")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idReservation;

    private LocalDate dateReservation = LocalDate.now();
    private String statut = "EN_COURS";
    private Double montantReservation;
    private Integer dureeValidite;

    @ManyToOne
    @JoinColumn(name = "id_client")
    private Client client;

    @ManyToOne
    @JoinColumn(name = "id_bien")
    private Bien bien;

    @ManyToOne
    @JoinColumn(name = "id_utilisateur")
    private Utilisateur commercial;
}