package com.uts.duts.modelo;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Evento {

    private int id;
    private String nombre;
    private String descripcion;
    private String lugar;
    private LocalDateTime fecha;
    private int cupos;
    private BigDecimal recompensaDuts;
    private int inscritos;     // calculado

    public Evento() {
    }

    public boolean isDaDuts() {
        return recompensaDuts != null && recompensaDuts.compareTo(BigDecimal.ZERO) > 0;
    }

    public int getCuposDisponibles() {
        return cupos - inscritos;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public String getLugar() { return lugar; }
    public void setLugar(String lugar) { this.lugar = lugar; }
    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }
    public int getCupos() { return cupos; }
    public void setCupos(int cupos) { this.cupos = cupos; }
    public BigDecimal getRecompensaDuts() { return recompensaDuts; }
    public void setRecompensaDuts(BigDecimal recompensaDuts) { this.recompensaDuts = recompensaDuts; }
    public int getInscritos() { return inscritos; }
    public void setInscritos(int inscritos) { this.inscritos = inscritos; }
    public String getFechaTexto() {
        return fecha == null ? "" : fecha.toString().replace('T', ' ').substring(0, 16);
    }
    /** Formato para input datetime-local. */
    public String getFechaInput() {
        return fecha == null ? "" : fecha.toString().substring(0, 16);
    }
}
