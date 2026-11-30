package com.uts.duts.dao;

import com.uts.duts.modelo.Movimiento;
import com.uts.duts.modelo.ResumenPeriodo;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface IMovimientoDAO {
    boolean crear(Movimiento m) throws Exception;
    Movimiento buscarPorId(int id) throws Exception;
    List<Movimiento> listarPorUsuario(int usuarioId, LocalDate desde, LocalDate hasta, String tipo) throws Exception;
    boolean actualizar(Movimiento m) throws Exception;
    boolean eliminar(int id, int usuarioId) throws Exception;
    BigDecimal saldo(int usuarioId) throws Exception;
    boolean transferir(int origenId, int destinoId, BigDecimal monto, String nota) throws Exception;
    List<ResumenPeriodo> resumenPorPeriodo(int usuarioId, String periodo) throws Exception;
}
