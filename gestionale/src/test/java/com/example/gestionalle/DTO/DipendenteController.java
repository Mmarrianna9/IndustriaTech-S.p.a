package com.example.gestionalle.DTO;

import com.example.gestionale.api.DipendenteDTO;
import com.example.gestionale.Entity.Dipendente;
import com.example.gestionale.Service.DipendenteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
    @RequestMapping("/api/dipendenti")
    public class DipendenteController {

        @Autowired
        private DipendenteService service;

        @GetMapping
        public ResponseEntity<List<DipendenteDTO>> getAll() {
            List<DipendenteDTO> lista = service.findAll()
                    .stream()
                    .map(MapperUtils::toDTO)
                    .toList();
            return ResponseEntity.ok(lista);
        }

        @PostMapping
        public ResponseEntity<DipendenteDTO> create(@Valid @RequestBody Dipendente d) {
            // Qui dovremmo usare il DTO di richiesta, ma per ora usiamo l'entità
            Dipendente salvato = service.save(d);
            return new ResponseEntity<>(MapperUtils::toDTO(salvato), HttpStatus.CREATED);
        }

        @GetMapping("/{id}")
        public ResponseEntity<DipendenteDTO> getById(@PathVariable Long id) {
            return ResponseEntity.ok(MapperUtils::toDTO(service.findById(id)));
        }
    }

