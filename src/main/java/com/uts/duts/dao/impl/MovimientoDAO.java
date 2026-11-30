package com.uts.duts.dao.impl;

import com.uts.duts.dao.IMovimientoDAO;
import com.uts.duts.modelo.Movimiento;
import com.uts.duts.modelo.ResumenPeriodo;
import com.uts.duts.util.Conexion;
import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class MovimientoDAO implements IMovimientoDAO {

    private static final String SIGNO =
            "CASE WHEN tipo IN ('INGRESO','RECIBIDO','EVENTO') THEN monto ELSE -monto END";

    private Movimiento mapear(ResultSet rs) throws SQLException {
        Movimiento m = new Movimiento();
        m.setId(rs.getInt("id"));
        m.setUsuarioId(rs.getInt("usuario_id"));
        m.setTipo(rs.getString("tipo"));
        m.setMonto(rs.getBigDecimal("monto"));
        m.setDescripcion(rs.getString("descripcion"));
        m.setFecha(rs.getTimestamp("fecha").toLocalDateTime());
        return m;
    }

    @Override
    public boolean crear(Movimiento m) throws Exception {
        try (Connection c = Conexion.getConexion()) {
            return insertar(c, m);
        }
    }

    private boolean insertar(Connection c, Movimiento m) throws SQLException {
        String sql = "INSERT INTO movimientos (usuario_id, tipo, monto, descripcion) VALUES (?,?,?,?)";
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, m.getUsuarioId());
            ps.setString(2, m.getTipo());
            ps.setBigDecimal(3, m.getMonto());
            ps.setString(4, m.getDescripcion());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public Movimiento buscarPorId(int id) throws Exception {
        try (Connection c = Conexion.getConexion();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM movimientos WHERE id = ?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        }
    }

    @Override
    public List<Movimiento> listarPorUsuario(int usuarioId, LocalDate desde, LocalDate hasta, String tipo) throws Exception {
        StringBuilder sql = new StringBuilder("SELECT * FROM movimientos WHERE usuario_id = ?");
        List<Object> params = new ArrayList<>();
        params.add(usuarioId);
        if (desde != null) { sql.append(" AND fecha >= ?"); params.add(Date.valueOf(desde)); }
        if (hasta != null) { sql.append(" AND fecha < ?"); params.add(Date.valueOf(hasta.plusDays(1))); }
        if (tipo != null && !tipo.isEmpty()) { sql.append(" AND tipo = ?"); params.add(tipo); }
        sql.append(" ORDER BY fecha DESC, id DESC");

        List<Movimiento> lista = new ArrayList<>();
        try (Connection c = Conexion.getConexion(); PreparedStatement ps = c.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) ps.setObject(i + 1, params.get(i));
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) lista.add(mapear(rs));
            }
        }
        return lista;
    }

    @Override
    public boolean actualizar(Movimiento m) throws Exception {
        String sql = "UPDATE movimientos SET tipo = ?, monto = ?, descripcion = ? "
                + "WHERE id = ? AND usuario_id = ? AND tipo IN ('INGRESO','EGRESO')";
        try (Connection c = Conexion.getConexion(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, m.getTipo());
            ps.setBigDecimal(2, m.getMonto());
            ps.setString(3, m.getDescripcion());
            ps.setInt(4, m.getId());
            ps.setInt(5, m.getUsuarioId());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean eliminar(int id, int usuarioId) throws Exception {
        String sql = "DELETE FROM movimientos WHERE id = ? AND usuario_id = ? AND tipo IN ('INGRESO','EGRESO')";
        try (Connection c = Conexion.getConexion(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setInt(2, usuarioId);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public BigDecimal saldo(int usuarioId) throws Exception {
        try (Connection c = Conexion.getConexion()) {
            return saldo(c, usuarioId);
        }
    }

    private BigDecimal saldo(Connection c, int usuarioId) throws SQLException {
        String sql = "SELECT COALESCE(SUM(" + SIGNO + "),0) FROM movimientos WHERE usuario_id = ?";
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, usuarioId);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getBigDecimal(1);
            }
        }
    }

    /** Envía DUTS de un usuario a otro dentro de una transacción. */
    @Override
    public boolean transferir(int origenId, int destinoId, BigDecimal monto, String nota) throws Exception {
        try (Connection c = Conexion.getConexion()) {
            c.setAutoCommit(false);
            try {
                if (saldo(c, origenId).compareTo(monto) < 0) {
                    c.rollback();
                    return false;
                }
                insertar(c, new Movimiento(origenId, "ENVIADO", monto, nota));
                insertar(c, new Movimiento(destinoId, "RECIBIDO", monto, nota));
                c.commit();
                return true;
            } catch (SQLException e) {
                c.rollback();
                throw e;
            }
        }
    }

    /** Agrupa ingresos y egresos por semana, mes, semestre o año. */
    @Override
    public List<ResumenPeriodo> resumenPorPeriodo(int usuarioId, String periodo) throws Exception {
        String expr;
        switch (periodo) {
            case "semana":   expr = "CONCAT(YEAR(fecha), '-S', LPAD(WEEK(fecha, 3), 2, '0'))"; break;
            case "mes":      expr = "DATE_FORMAT(fecha, '%Y-%m')"; break;
            case "semestre": expr = "CONCAT(YEAR(fecha), '-', IF(MONTH(fecha) <= 6, '1', '2'))"; break;
            default:         expr = "CAST(YEAR(fecha) AS CHAR)";
        }
        String sql = "SELECT " + expr + " AS periodo, "
                + "SUM(CASE WHEN tipo IN ('INGRESO','RECIBIDO','EVENTO') THEN monto ELSE 0 END) AS ingresos, "
                + "SUM(CASE WHEN tipo IN ('EGRESO','ENVIADO') THEN monto ELSE 0 END) AS egresos "
                + "FROM movimientos WHERE usuario_id = ? GROUP BY periodo ORDER BY periodo";
        List<ResumenPeriodo> lista = new ArrayList<>();
        try (Connection c = Conexion.getConexion(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, usuarioId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new ResumenPeriodo(rs.getString(1), rs.getBigDecimal(2), rs.getBigDecimal(3)));
                }
            }
        }
        return lista;
    }
}
