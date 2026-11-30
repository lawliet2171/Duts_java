package com.uts.duts.dao.impl;

import com.uts.duts.dao.IUsuarioDAO;
import com.uts.duts.modelo.Usuario;
import com.uts.duts.util.Conexion;
import com.uts.duts.util.Seguridad;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO implements IUsuarioDAO {

    private Usuario mapear(ResultSet rs) throws SQLException {
        Usuario u = new Usuario();
        u.setId(rs.getInt("id"));
        u.setNombre(rs.getString("nombre"));
        u.setCodigo(rs.getString("codigo"));
        u.setCorreo(rs.getString("correo"));
        u.setPrograma(rs.getString("programa"));
        u.setRol(rs.getString("rol"));
        Timestamp t = rs.getTimestamp("fecha_registro");
        if (t != null) u.setFechaRegistro(t.toLocalDateTime());
        return u;
    }

    @Override
    public Usuario login(String correo, String password) throws Exception {
        String sql = "SELECT * FROM usuarios WHERE correo = ? AND password = ?";
        try (Connection c = Conexion.getConexion(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, correo);
            ps.setString(2, Seguridad.sha256(password));
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        }
    }

    @Override
    public boolean registrar(Usuario u) throws Exception {
        String sql = "INSERT INTO usuarios (nombre, codigo, correo, password, programa, rol) VALUES (?,?,?,?,?,?)";
        try (Connection c = Conexion.getConexion(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getCodigo());
            ps.setString(3, u.getCorreo());
            ps.setString(4, Seguridad.sha256(u.getPassword()));
            ps.setString(5, u.getPrograma());
            ps.setString(6, u.getRol() == null ? "USUARIO" : u.getRol());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public Usuario buscarPorId(int id) throws Exception {
        try (Connection c = Conexion.getConexion();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM usuarios WHERE id = ?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        }
    }

    @Override
    public Usuario buscarPorCorreoOCodigo(String valor) throws Exception {
        try (Connection c = Conexion.getConexion();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM usuarios WHERE correo = ? OR codigo = ?")) {
            ps.setString(1, valor);
            ps.setString(2, valor);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        }
    }

    @Override
    public boolean existeCorreoOCodigo(String correo, String codigo) throws Exception {
        try (Connection c = Conexion.getConexion();
             PreparedStatement ps = c.prepareStatement("SELECT 1 FROM usuarios WHERE correo = ? OR codigo = ?")) {
            ps.setString(1, correo);
            ps.setString(2, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    @Override
    public boolean actualizar(Usuario u) throws Exception {
        String sql = "UPDATE usuarios SET nombre = ?, correo = ?, programa = ? WHERE id = ?";
        try (Connection c = Conexion.getConexion(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getCorreo());
            ps.setString(3, u.getPrograma());
            ps.setInt(4, u.getId());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean cambiarPassword(int id, String nuevaPassword) throws Exception {
        try (Connection c = Conexion.getConexion();
             PreparedStatement ps = c.prepareStatement("UPDATE usuarios SET password = ? WHERE id = ?")) {
            ps.setString(1, Seguridad.sha256(nuevaPassword));
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        }
    }

    /** Devuelve [nombre, programa, saldo] de los usuarios con más DUTS. */
    @Override
    public List<Object[]> ranking(int limite) throws Exception {
        String sql = "SELECT u.nombre, u.programa, COALESCE(SUM(CASE WHEN m.tipo IN ('INGRESO','RECIBIDO','EVENTO') "
                + "THEN m.monto ELSE -m.monto END),0) AS saldo "
                + "FROM usuarios u LEFT JOIN movimientos m ON m.usuario_id = u.id "
                + "WHERE u.rol = 'USUARIO' GROUP BY u.id, u.nombre, u.programa ORDER BY saldo DESC LIMIT ?";
        List<Object[]> lista = new ArrayList<>();
        try (Connection c = Conexion.getConexion(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, limite);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new Object[]{rs.getString(1), rs.getString(2), rs.getBigDecimal(3)});
                }
            }
        }
        return lista;
    }
}
