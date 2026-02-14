package com.example.gestionale.Controller;

import com.example.gestionale.Entity.Reparto;
import com.example.gestionale.Service.RepartoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/reparti")
public class RepartoController {


        @Autowired
        private RepartoService repartoService;

        @GetMapping
        public ResponseEntity<List<Reparto>> getAll() {
            return ResponseEntity.ok(repartoService.findAll());
        }

        @PostMapping
        public ResponseEntity<Reparto> create(@Valid @RequestBody Reparto reparto) {
            return new ResponseEntity<>(repartoService.save(reparto), HttpStatus.CREATED);
        }

        @GetMapping("/{id}")
        public ResponseEntity<Reparto> getById(@PathVariable Long id) {
            return ResponseEntity.ok(repartoService.findById(id));
        }

        @DeleteMapping("/{id}")
        public ResponseEntity<Void> delete(@PathVariable Long id) {
            repartoService.delete(id);
            return ResponseEntity.noContent().build(); // Ritorna HTTP 204
        }
    }

