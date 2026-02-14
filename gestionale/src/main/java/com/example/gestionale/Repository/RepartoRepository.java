package com.example.gestionale.Repository;

import com.example.gestionale.Entity.Reparto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
    public interface RepartoRepository extends JpaRepository<Reparto, Long> {

        // Trova un reparto tramite il nome esatto
        Optional<Reparto> findByNome(String nome);

        // Trova reparti che contengono una determinata parola nel nome (es. "Sviluppo")
        List<Reparto> findByNomeContainingIgnoreCase(String parteDelNome);
    }

