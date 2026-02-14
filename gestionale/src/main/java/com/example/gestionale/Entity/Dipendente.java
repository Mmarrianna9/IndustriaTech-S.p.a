package com.example.gestionale.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Entity
    @Table(name = "dipendenti")
    @Data
    public class Dipendente {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @NotBlank(message = "Nome obbligatorio")
        private String nome;

        @NotBlank(message = "Cognome obbligatorio")
        private String cognome;

        @Email(message = "Email non valida")
        @Column(unique = true)
        private String email;

        private String ruolo;

        @Positive(message = "Lo stipendio deve essere positivo")
        private Double stipendio;

        private LocalDate dataAssunzione;

        @ManyToOne
        @JoinColumn(name = "reparto_id")
        private Reparto reparto;

        @ManyToMany(mappedBy = "dipendenti")
        private List<Progetto> progetti;
    }

