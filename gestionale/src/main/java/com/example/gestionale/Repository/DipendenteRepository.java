package com.example.gestionale.Repository;

import com.example.gestionale.Entity.Dipendente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface DipendenteRepository extends JpaRepository<Dipendente, Long> {
    Optional<Dipendente> findByEmail(String email);
    List<Dipendente> findByRuolo(String ruolo);
    List<Dipendente> findByStipendioGreaterThan(Double stipendio);
}
