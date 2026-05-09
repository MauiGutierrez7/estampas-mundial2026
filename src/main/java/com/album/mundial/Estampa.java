package com.album.mundial;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Estampa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String equipo;
    private Integer numero;
    private Boolean obtenida;

    // 👇 NUEVO CAMPO 👇
    private Integer repetidas;

    public Estampa() {}

    public Estampa(String equipo, Integer numero, Boolean obtenida) {
        this.equipo = equipo;
        this.numero = numero;
        this.obtenida = obtenida;
        this.repetidas = 0; // Por defecto nacen con 0 repetidas
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getEquipo() { return equipo; }
    public void setEquipo(String equipo) { this.equipo = equipo; }
    public Integer getNumero() { return numero; }
    public void setNumero(Integer numero) { this.numero = numero; }
    public Boolean getObtenida() { return obtenida; }
    public void setObtenida(Boolean obtenida) { this.obtenida = obtenida; }

    // 👇 NUEVOS GETTERS Y SETTERS 👇
    public Integer getRepetidas() {
        return repetidas == null ? 0 : repetidas; // Protege los registros viejos
    }
    public void setRepetidas(Integer repetidas) { this.repetidas = repetidas; }
}