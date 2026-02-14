package com.example.gestionale.api;

import java.math.BigDecimal;

public class DipendenteDTO {
    private Long id;
    private String nome;
    private String cognome;
    private String ruolo;
    private BigDecimal stipendio;

    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}

    public String getNome() {return nome;}
    public void setNome(String nome) {this.nome = nome;}

    public String getCognome() {
        return cognome;}
    public void setCognome(String cognome) {
        this.cognome = cognome;}

    public String getRuolo() {
        return ruolo;}
    public void setRuolo(String ruolo) {
        this.ruolo = ruolo;}

    public BigDecimal getStipendio() {
        return stipendio;}
    public void setStipendio(BigDecimal stipendio) {
        this.stipendio = stipendio;}

/*    public DipendenteDTO() {}*/
}
