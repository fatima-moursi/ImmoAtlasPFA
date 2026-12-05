
package com.immobilier.repository;

import com.immobilier.entity.Paiement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PaiementRepository extends JpaRepository<Paiement, Long> {

    List<Paiement> findByVenteIdVente(Long idVente);
}