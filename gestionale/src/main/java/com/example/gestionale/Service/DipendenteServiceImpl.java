package com.example.gestionale.Service;

import com.example.gestionale.Entity.Dipendente;
import com.example.gestionale.Entity.Reparto;
import com.example.gestionale.Repository.DipendenteRepository;
import com.example.gestionale.Repository.RepartoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class DipendenteServiceImpl  implements DipendenteService{
    @Autowired
    private DipendenteRepository repository;

    @Override
    public List<Dipendente> findAll() {
        return repository.findAll();
    }

    @Override
    public Dipendente findById(Long id) {
        // Gestione base errore (Esercizio 17 - inizieremo a personalizzarlo dopo)
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Dipendente non trovato con ID: " + id));
    }

    @Override
    public Dipendente save(Dipendente dipendente) {
        // 1. Controllo univocità Email (Logica di Business)
        Optional<Dipendente> esistente = repository.findByEmail(dipendente.getEmail());
        if (esistente.isPresent()) {
            throw new RuntimeException("Errore: L'email " + dipendente.getEmail() + " è già associata a un altro dipendente.");
        }
        // 2. Controllo coerenza stipendio
        if (dipendente.getStipendio() != null && dipendente.getStipendio() < 800) {
            throw new RuntimeException("Lo stipendio inserito è inferiore al minimo contrattuale di IndustriaTech.");
        }
        return repository.save(dipendente);
    }

    @Override
    public Dipendente update(Long id, Dipendente dettagliDipendente) {
        Dipendente esistente = findById(id);

        esistente.setNome(dettagliDipendente.getNome());
        esistente.setCognome(dettagliDipendente.getCognome());
        esistente.setEmail(dettagliDipendente.getEmail());
        esistente.setRuolo(dettagliDipendente.getRuolo());
        esistente.setStipendio(dettagliDipendente.getStipendio());

        return repository.save(esistente);
    }

    @Override
    public void delete(Long id) {
        Dipendente esistente = findById(id);
        repository.delete(esistente);
    }

    public Dipendente aggiornaStipendio(Long id, double importo) {
        if (importo <= 0) {
            throw new IllegalArgumentException("L'importo deve essere positivo");
        }
        Dipendente d = findById(id);
        d.setStipendio(importo);
        return repository.save(d);
    }
    public Dipendente trasferisciDipendente(Long idDipendente, Long idNuovoReparto, RepartoRepository repartoRepo) {
        Dipendente d = findById(idDipendente);
        Reparto nuovoReparto = repartoRepo.findById(idNuovoReparto)
                .orElseThrow(() -> new RuntimeException("Reparto non trovato"));

        d.setReparto(nuovoReparto);
        return repository.save(d);
    }
}
