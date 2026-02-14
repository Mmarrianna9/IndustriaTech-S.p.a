package com.example.gestionale.Entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;
    @Entity
    @Table(name = "progetti")
    @Data
    public class Progetto {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String titolo;
        private Double budget;

        @ManyToMany
        @JoinTable(
                name = "progetto_dipendente",
                joinColumns = @JoinColumn(name = "progetto_id"),
                inverseJoinColumns = @JoinColumn(name = "dipendente_id")
        )
        private List<Dipendente> dipendenti;
    }

