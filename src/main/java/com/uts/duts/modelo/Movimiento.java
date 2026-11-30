package com.uts.duts.modelo;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/** Movimiento de DUTS (dinero digital) de un usuario. */
public class Movimiento {

    private int id;
    private int usuarioId;
    private String tipo;          // INGRESO, EGRESO, ENVIADO, RECIBIDO, EVENTO
    private BigDecimal monto;
    private String descripcion;
    private LocalDateTime fecha;

    public Movimiento() {
    }

    public Movimiento(int usuarioId, String tipo, BigDecimal monto, String descripcion) {
        this.usuarioId = usuarioId;
        this.tipo = tipo;
        this.monto = monto;
        this.descripcion = descripcion;
    }

    /** Indica si el movimiento suma al saldo. */
    public boolean isEntrada() {
        return "INGRESO".equals(tipo) || "RECIBIDO".equals(tipo) || "EVENTO".equals(tipo);
    }

    /** Solo los ingresos y egresos manuales se pueden editar o eliminar. */
    public boolean isEditable() {
        return "INGRESO".equals(tipo) || "EGRESO".equals(tipo);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getUsuarioId() { return usuarioId; }
    public void setUsuarioId(int usuarioId) { this.usuarioId = usuarioId; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public BigDecimal getMonto() { return monto; }
    public void setMonto(BigDecimal monto) { this.monto = monto; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }
    public String getFechaTexto() {
        return fecha == null ? "" : fecha.toString().replace('T', ' ').substring(0, 16);
    }
}
