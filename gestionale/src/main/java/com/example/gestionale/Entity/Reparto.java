package com.example.gestionale.Entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "reparti")
@Data
public class Reparto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Il nome del reparto è obbligatorio")
    private String nome;

    private String descrizione;

    // Relazione Uno-a-Molti con Dipendente
    @OneToMany(mappedBy = "reparto", cascade = CascadeType.ALL)
    private List<Dipendente> dipendenti;

    // Date automatiche (Esercizio 6)
    private LocalDateTime dataCreazione;
    private LocalDateTime dataUltimoAggiornamento;

    @PrePersist
    protected void onCreate() { dataCreazione = LocalDateTime.now(); }
    @PreUpdate
    protected void onUpdate() { dataUltimoAggiornamento = LocalDateTime.now(); }
}
