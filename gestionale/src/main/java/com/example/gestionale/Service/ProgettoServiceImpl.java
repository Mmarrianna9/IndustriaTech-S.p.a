package com.example.gestionale.Service;

import com.example.gestionale.Entity.Dipendente;
import com.example.gestionale.Entity.Progetto;
import com.example.gestionale.Repository.DipendenteRepository;
import com.example.gestionale.Repository.ProgettoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
    @Transactional
    public class ProgettoServiceImpl implements ProgettoService {

        @Autowired
        private ProgettoRepository progettoRepository;

        @Autowired
        private DipendenteRepository dipendenteRepository;

        @Override
        public List<Progetto> findAll() {
            return progettoRepository.findAll();
        }

        @Override
        public Progetto findById(Long id) {
            return progettoRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Progetto non trovato con ID: " + id));
        }

        @Override
        public Progetto save(Progetto progetto) {
            // Logica di business: il budget non può essere negativo (Esercizio 12)
            if (progetto.getBudget() != null && progetto.getBudget() < 0) {
                throw new RuntimeException("Il budget del progetto non può essere negativo");
            }
            return progettoRepository.save(progetto);
        }

        @Override
        public void delete(Long id) {
            Progetto p = findById(id);
            progettoRepository.delete(p);
        }

        @Override
        public Progetto assegnaDipendenteAProgetto(Long idDipendente, Long idProgetto) {
            // 1. Recupero le due entità
            Progetto progetto = findById(idProgetto);
            Dipendente dipendente = dipendenteRepository.findById(idDipendente)
                    .orElseThrow(() -> new RuntimeException("Dipendente non trovato con ID: " + idDipendente));

            // 2. Controllo se il dipendente è già assegnato per evitare duplicati
            if (progetto.getDipendenti().contains(dipendente)) {
                throw new RuntimeException("Il dipendente è già assegnato a questo progetto");
            }

            // 3. Aggiungo il dipendente alla lista del progetto
            progetto.getDipendenti().add(dipendente);

            // 4. Salvo il progetto (Hibernate aggiornerà la tabella progetto_dipendente)
            return progettoRepository.save(progetto);
        }

        @Override
        public List<Progetto> findByBudgetSuperiore(Double budget) {
            return progettoRepository.findByBudgetGreaterThan(budget);
        }
    }

