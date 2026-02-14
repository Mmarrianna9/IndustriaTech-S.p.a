package com.example.gestionale.Service;

import com.example.gestionale.Entity.Reparto;
import com.example.gestionale.Repository.RepartoRepository;
import jakarta.transaction.Transactional;
import org.antlr.v4.runtime.misc.LogManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
    @Transactional
    public class RepartoServiceImpl implements RepartoService {

        @Autowired
        private RepartoRepository repository;

        @Override
        public List<Reparto> findAll() {
            return repository.findAll();
        }

        @Override
        public Reparto findById(Long id) {
            return repository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Reparto non trovato con ID: " + id));
        }

    @Override
        public Reparto save(Reparto reparto) {
        LogManager repartoRepository;
        return repository.save(reparto);
    }

/*    @Override
        public Reparto save(Reparto reparto) {
            // Regola di business: nome reparto univoco
            Optional<Reparto> esistente = repository.findByNome(reparto.getNome());
            if (esistente.isPresent()) {
                throw new RuntimeException("Esiste già un reparto con questo nome: " + reparto.getNome());
            }
            return repository.save(reparto);
        }*/

        @Override
        public void delete(Long id) {
            // Esercizio 20: Verifica coerenza relazionale
            Reparto r = findById(id);
            if (!r.getDipendenti().isEmpty()) {
                throw new RuntimeException("Impossibile eliminare: il reparto ha ancora dipendenti associati!");
            }
            repository.delete(r);
        }

        @Override
        public Reparto findByNome(String nome) {
            return repository.findByNome(nome)
                    .orElseThrow(() -> new RuntimeException("Reparto non trovato con nome: " + nome));
        }
    }

