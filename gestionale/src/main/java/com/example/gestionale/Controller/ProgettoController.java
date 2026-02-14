package com.example.gestionale.Controller;


import com.example.gestionale.Entity.Progetto;
import com.example.gestionale.Service.ProgettoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
    @RequestMapping("/api/progetti")
    public class ProgettoController {

        @Autowired
        private ProgettoService progettoService;

        @GetMapping
        public ResponseEntity<List<Progetto>> getAll() {
            return ResponseEntity.ok(progettoService.findAll());
        }

        @PostMapping
        public ResponseEntity<Progetto> create(@Valid @RequestBody Progetto progetto) {
            return new ResponseEntity<>(progettoService.save(progetto), HttpStatus.CREATED);
        }

        // Endpoint cruciale: Assegnazione Dipendente a Progetto (Esercizio 16)
        // URL Esempio: PUT /api/progetti/5/assegna/12
        @PutMapping("/{idProgetto}/assegna/{idDipendente}")
        public ResponseEntity<Progetto> assegnaDipendente(
                @PathVariable Long idProgetto,
                @PathVariable Long idDipendente) {

            Progetto progettoAggiornato = progettoService.assegnaDipendenteAProgetto(idDipendente, idProgetto);
            return ResponseEntity.ok(progettoAggiornato);
        }

        @GetMapping("/ricerca-budget")
        public ResponseEntity<List<Progetto>> getByBudget(@RequestParam Double min) {
            return ResponseEntity.ok(progettoService.findByBudgetSuperiore(min));
        }
    }

