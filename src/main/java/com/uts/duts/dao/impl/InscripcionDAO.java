package com.uts.duts.dao.impl;

import com.uts.duts.dao.IInscripcionDAO;
import com.uts.duts.modelo.Evento;
import com.uts.duts.modelo.Inscripcion;
import com.uts.duts.util.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class InscripcionDAO implements IInscripcionDAO {

    @Override
    public boolean inscribir(int usuarioId, int eventoId) throws Exception {
        try (Connection c = Conexion.getConexion();
             PreparedStatement ps = c.prepareStatement("INSERT INTO inscripciones (usuario_id, evento_id) VALUES (?,?)")) {
            ps.setInt(1, usuarioId);
            ps.setInt(2, eventoId);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean darDeBaja(int usuarioId, int eventoId) throws Exception {
        String sql = "DELETE FROM inscripciones WHERE usuario_id = ? AND evento_id = ? AND asistio = FALSE";
        try (Connection c = Conexion.getConexion(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, usuarioId);
            ps.setInt(2, eventoId);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean estaInscrito(int usuarioId, int eventoId) throws Exception {
        try (Connection c = Conexion.getConexion();
             PreparedStatement ps = c.prepareStatement("SELECT 1 FROM inscripciones WHERE usuario_id = ? AND evento_id = ?")) {
            ps.setInt(1, usuarioId);
            ps.setInt(2, eventoId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    @Override
    public List<Evento> eventosDeUsuario(int usuarioId) throws Exception {
        String sql = "SELECT e.*, (SELECT COUNT(*) FROM inscripciones x WHERE x.evento_id = e.id) AS inscritos "
                + "FROM eventos e JOIN inscripciones i ON i.evento_id = e.id WHERE i.usuario_id = ? ORDER BY e.fecha";
        List<Evento> lista = new ArrayList<>();
        try (Connection c = Conexion.getConexion(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, usuarioId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) lista.add(EventoDAO.mapear(rs));
            }
        }
        return lista;
    }

    @Override
    public List<Integer> idsEventosDeUsuario(int usuarioId) throws Exception {
        List<Integer> ids = new ArrayList<>();
        try (Connection c = Conexion.getConexion();
             PreparedStatement ps = c.prepareStatement("SELECT evento_id FROM inscripciones WHERE usuario_id = ?")) {
            ps.setInt(1, usuarioId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) ids.add(rs.getInt(1));
            }
        }
        return ids;
    }

    @Override
    public List<Inscripcion> inscritosDeEvento(int eventoId) throws Exception {
        String sql = "SELECT i.*, u.nombre, u.codigo FROM inscripciones i JOIN usuarios u ON u.id = i.usuario_id "
                + "WHERE i.evento_id = ? ORDER BY u.nombre";
        List<Inscripcion> lista = new ArrayList<>();
        try (Connection c = Conexion.getConexion(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, eventoId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Inscripcion i = new Inscripcion();
                    i.setId(rs.getInt("id"));
                    i.setUsuarioId(rs.getInt("usuario_id"));
                    i.setEventoId(rs.getInt("evento_id"));
                    i.setFechaInscripcion(rs.getTimestamp("fecha_inscripcion").toLocalDateTime());
                    i.setAsistio(rs.getBoolean("asistio"));
                    i.setNombreUsuario(rs.getString("nombre"));
                    i.setCodigoUsuario(rs.getString("codigo"));
                    lista.add(i);
                }
            }
        }
        return lista;
    }

    /** Marca la asistencia y entrega los DUTS del evento (transacción). */
    @Override
    public boolean confirmarAsistencia(int inscripcionId) throws Exception {
        try (Connection c = Conexion.getConexion()) {
            c.setAutoCommit(false);
            try {
                int usuarioId, eventoId;
                try (PreparedStatement ps = c.prepareStatement(
                        "SELECT usuario_id, evento_id FROM inscripciones WHERE id = ? AND asistio = FALSE")) {
                    ps.setInt(1, inscripcionId);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) { c.rollback(); return false; }
                        usuarioId = rs.getInt(1);
                        eventoId = rs.getInt(2);
                    }
                }
                try (PreparedStatement ps = c.prepareStatement("UPDATE inscripciones SET asistio = TRUE WHERE id = ?")) {
                    ps.setInt(1, inscripcionId);
                    ps.executeUpdate();
                }
                try (PreparedStatement ps = c.prepareStatement(
                        "INSERT INTO movimientos (usuario_id, tipo, monto, descripcion) "
                        + "SELECT ?, 'EVENTO', recompensa_duts, CONCAT('Asistencia a ', nombre) "
                        + "FROM eventos WHERE id = ? AND recompensa_duts > 0")) {
                    ps.setInt(1, usuarioId);
                    ps.setInt(2, eventoId);
                    ps.executeUpdate();
                }
                c.commit();
                return true;
            } catch (SQLException e) {
                c.rollback();
                throw e;
            }
        }
    }
}
