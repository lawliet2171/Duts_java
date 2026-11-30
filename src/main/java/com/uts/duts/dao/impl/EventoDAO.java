package com.uts.duts.dao.impl;

import com.uts.duts.dao.IEventoDAO;
import com.uts.duts.modelo.Evento;
import com.uts.duts.util.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EventoDAO implements IEventoDAO {

    private static final String SELECT = "SELECT e.*, (SELECT COUNT(*) FROM inscripciones i WHERE i.evento_id = e.id) AS inscritos FROM eventos e";

    static Evento mapear(ResultSet rs) throws SQLException {
        Evento e = new Evento();
        e.setId(rs.getInt("id"));
        e.setNombre(rs.getString("nombre"));
        e.setDescripcion(rs.getString("descripcion"));
        e.setLugar(rs.getString("lugar"));
        e.setFecha(rs.getTimestamp("fecha").toLocalDateTime());
        e.setCupos(rs.getInt("cupos"));
        e.setRecompensaDuts(rs.getBigDecimal("recompensa_duts"));
        e.setInscritos(rs.getInt("inscritos"));
        return e;
    }

    private void llenar(PreparedStatement ps, Evento e) throws SQLException {
        ps.setString(1, e.getNombre());
        ps.setString(2, e.getDescripcion());
        ps.setString(3, e.getLugar());
        ps.setTimestamp(4, Timestamp.valueOf(e.getFecha()));
        ps.setInt(5, e.getCupos());
        ps.setBigDecimal(6, e.getRecompensaDuts());
    }

    @Override
    public boolean crear(Evento e) throws Exception {
        String sql = "INSERT INTO eventos (nombre, descripcion, lugar, fecha, cupos, recompensa_duts) VALUES (?,?,?,?,?,?)";
        try (Connection c = Conexion.getConexion(); PreparedStatement ps = c.prepareStatement(sql)) {
            llenar(ps, e);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public Evento buscarPorId(int id) throws Exception {
        try (Connection c = Conexion.getConexion(); PreparedStatement ps = c.prepareStatement(SELECT + " WHERE e.id = ?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        }
    }

    @Override
    public List<Evento> listar(String busqueda, boolean soloConDuts) throws Exception {
        StringBuilder sql = new StringBuilder(SELECT + " WHERE 1=1");
        boolean hayBusqueda = busqueda != null && !busqueda.isBlank();
        if (hayBusqueda) sql.append(" AND (e.nombre LIKE ? OR e.lugar LIKE ?)");
        if (soloConDuts) sql.append(" AND e.recompensa_duts > 0");
        sql.append(" ORDER BY e.fecha");

        List<Evento> lista = new ArrayList<>();
        try (Connection c = Conexion.getConexion(); PreparedStatement ps = c.prepareStatement(sql.toString())) {
            if (hayBusqueda) {
                ps.setString(1, "%" + busqueda.trim() + "%");
                ps.setString(2, "%" + busqueda.trim() + "%");
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) lista.add(mapear(rs));
            }
        }
        return lista;
    }

    @Override
    public boolean actualizar(Evento e) throws Exception {
        String sql = "UPDATE eventos SET nombre=?, descripcion=?, lugar=?, fecha=?, cupos=?, recompensa_duts=? WHERE id=?";
        try (Connection c = Conexion.getConexion(); PreparedStatement ps = c.prepareStatement(sql)) {
            llenar(ps, e);
            ps.setInt(7, e.getId());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean eliminar(int id) throws Exception {
        try (Connection c = Conexion.getConexion(); PreparedStatement ps = c.prepareStatement("DELETE FROM eventos WHERE id = ?")) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}
