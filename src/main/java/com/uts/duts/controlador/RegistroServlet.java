package com.uts.duts.controlador;

import com.uts.duts.dao.IMovimientoDAO;
import com.uts.duts.dao.IUsuarioDAO;
import com.uts.duts.dao.impl.MovimientoDAO;
import com.uts.duts.dao.impl.UsuarioDAO;
import com.uts.duts.modelo.Movimiento;
import com.uts.duts.modelo.Usuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;

@WebServlet("/registro")
public class RegistroServlet extends BaseServlet {

    private final IUsuarioDAO usuarioDAO = new UsuarioDAO();
    private final IMovimientoDAO movimientoDAO = new MovimientoDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        vista(req, resp, "registro");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String nombre = req.getParameter("nombre");
        String codigo = req.getParameter("codigo");
        String correo = req.getParameter("correo");
        String programa = req.getParameter("programa");
        String password = req.getParameter("password");
        String confirmar = req.getParameter("confirmar");

        String error = null;
        if (vacio(nombre) || vacio(codigo) || vacio(correo) || vacio(password)) {
            error = "Todos los campos obligatorios deben estar llenos.";
        } else if (!correo.matches("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$")) {
            error = "El correo no es válido.";
        } else if (password.length() < 6) {
            error = "La contraseña debe tener mínimo 6 caracteres.";
        } else if (!password.equals(confirmar)) {
            error = "Las contraseñas no coinciden.";
        }

        try {
            if (error == null && usuarioDAO.existeCorreoOCodigo(correo.trim(), codigo.trim())) {
                error = "Ya existe un usuario con ese correo o código.";
            }
            if (error != null) {
                req.setAttribute("error", error);
                vista(req, resp, "registro");
                return;
            }
            Usuario u = new Usuario(nombre.trim(), codigo.trim(), correo.trim(), password, programa);
            usuarioDAO.registrar(u);
            // Bono de bienvenida
            Usuario creado = usuarioDAO.buscarPorCorreoOCodigo(correo.trim());
            movimientoDAO.crear(new Movimiento(creado.getId(), "INGRESO", new BigDecimal("50"), "Bono de bienvenida"));
            exito(req, "Registro exitoso. Recibiste 50 DUTS de bienvenida, ya puedes iniciar sesión.");
            redirigir(req, resp, "/login");
        } catch (Exception e) {
            fallo(req, resp, e);
        }
    }
}
