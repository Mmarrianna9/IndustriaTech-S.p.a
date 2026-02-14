package com.example.gestionale.Service;

import com.example.gestionale.Entity.Dipendente;

import java.util.List;

public interface DipendenteService {
    List<Dipendente> findAll();
    Dipendente findById(Long id);
    Dipendente save(Dipendente dipendente);
    Dipendente update(Long id, Dipendente dipendente);
    void delete(Long id);
}
