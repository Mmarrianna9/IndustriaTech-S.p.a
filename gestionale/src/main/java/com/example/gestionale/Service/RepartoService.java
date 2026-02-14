package com.example.gestionale.Service;

import com.example.gestionale.Entity.Reparto;

import java.util.List;

public interface RepartoService {
    List<Reparto> findAll();
    Reparto findById(Long id);
    Reparto save(Reparto reparto);
    void delete(Long id);
    // Metodo extra per la logica di business
    Reparto findByNome(String nome);
}
