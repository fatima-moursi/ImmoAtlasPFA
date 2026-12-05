package com.immobilier.repository;

import com.immobilier.entity.Bien;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BienRepository extends JpaRepository<Bien, Long> {

    List<Bien> findByStatut(String statut);

    boolean existsByReference(String reference);
}
