package com.uts.duts.modelo;

import java.math.BigDecimal;

/** Totales de DUTS agrupados por un periodo (semana, mes, semestre o año). */
public class ResumenPeriodo {

    private String periodo;
    private BigDecimal ingresos;
    private BigDecimal egresos;

    public ResumenPeriodo(String periodo, BigDecimal ingresos, BigDecimal egresos) {
        this.periodo = periodo;
        this.ingresos = ingresos;
        this.egresos = egresos;
    }

    public String getPeriodo() { return periodo; }
    public BigDecimal getIngresos() { return ingresos; }
    public BigDecimal getEgresos() { return egresos; }
    public BigDecimal getNeto() { return ingresos.subtract(egresos); }
}
