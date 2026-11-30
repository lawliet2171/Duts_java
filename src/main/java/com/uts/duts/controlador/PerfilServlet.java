package com.uts.duts.controlador;

import com.uts.duts.dao.IMovimientoDAO;
import com.uts.duts.dao.IUsuarioDAO;
import com.uts.duts.dao.impl.MovimientoDAO;
import com.uts.duts.dao.impl.UsuarioDAO;
import com.uts.duts.modelo.Usuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/perfil")
public class PerfilServlet extends BaseServlet {

    private final IUsuarioDAO usuarioDAO = new UsuarioDAO();
    private final IMovimientoDAO movimientoDAO = new MovimientoDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            req.setAttribute("saldo", movimientoDAO.saldo(usuario(req).getId()));
            vista(req, resp, "perfil");
        } catch (Exception e) {
            fallo(req, resp, e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Usuario u = usuario(req);
        String accion = req.getParameter("accion");
        try {
            if ("actualizar".equals(accion)) {
                String nombre = req.getParameter("nombre");
                String correo = req.getParameter("correo");
                if (vacio(nombre) || vacio(correo)) {
                    error(req, "Nombre y correo son obligatorios.");
                } else {
                    Usuario otro = usuarioDAO.buscarPorCorreoOCodigo(correo.trim());
                    if (otro != null && otro.getId() != u.getId()) {
                        error(req, "Ese correo ya está en uso.");
                    } else {
                        u.setNombre(nombre.trim());
                        u.setCorreo(correo.trim());
                        u.setPrograma(req.getParameter("programa"));
                        usuarioDAO.actualizar(u);
                        exito(req, "Perfil actualizado.");
                    }
                }
            } else if ("password".equals(accion)) {
                String actual = req.getParameter("actual");
                String nueva = req.getParameter("nueva");
                if (vacio(actual) || usuarioDAO.login(u.getCorreo(), actual) == null) {
                    error(req, "La contraseña actual es incorrecta.");
                } else if (vacio(nueva) || nueva.length() < 6) {
                    error(req, "La nueva contraseña debe tener mínimo 6 caracteres.");
                } else {
                    usuarioDAO.cambiarPassword(u.getId(), nueva);
                    exito(req, "Contraseña actualizada.");
                }
            }
            redirigir(req, resp, "/perfil");
        } catch (Exception e) {
            fallo(req, resp, e);
        }
    }
}
