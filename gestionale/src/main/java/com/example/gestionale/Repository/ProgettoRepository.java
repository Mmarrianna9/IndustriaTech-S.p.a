package com.example.gestionale.Repository;

import com.example.gestionale.Entity.Progetto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ProgettoRepository extends JpaRepository<Progetto,Long> {
    // Trova progetti con budget superiore a una certa cifra (Esercizio 8)
    List<Progetto> findByBudgetGreaterThan(Double budget);

    // Trova progetti per titolo (ricerca parziale)
    List<Progetto> findByTitoloContainingIgnoreCase(String titolo);

    // Trova tutti i progetti che iniziano dopo una certa data
    List<Progetto> findByDataInizioAfter(LocalDate data);
}
