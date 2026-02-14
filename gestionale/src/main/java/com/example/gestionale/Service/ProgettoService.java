package com.example.gestionale.Service;

import com.example.gestionale.Entity.Progetto;
import com.example.gestionale.Entity.Reparto;

import java.util.List;

public interface ProgettoService {
    List<Progetto> findAll();
    Progetto findById(Long id);
    Progetto save(Progetto progetto);
    void delete(Long id);

    Progetto assegnaDipendenteAProgetto(Long idDipendente, Long idProgetto);

    List<Progetto> findByBudgetSuperiore(Double budget);
}
