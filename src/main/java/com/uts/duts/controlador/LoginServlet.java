package com.uts.duts.controlador;

import com.uts.duts.dao.IUsuarioDAO;
import com.uts.duts.dao.impl.UsuarioDAO;
import com.uts.duts.modelo.Usuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends BaseServlet {

    private final IUsuarioDAO dao = new UsuarioDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        vista(req, resp, "login");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String correo = req.getParameter("correo");
        String password = req.getParameter("password");
        if (vacio(correo) || vacio(password)) {
            req.setAttribute("error", "Ingrese correo y contraseña.");
            vista(req, resp, "login");
            return;
        }
        try {
            Usuario u = dao.login(correo.trim(), password);
            if (u == null) {
                req.setAttribute("error", "Correo o contraseña incorrectos.");
                vista(req, resp, "login");
                return;
            }
            req.getSession().setAttribute("usuario", u);
            redirigir(req, resp, "/inicio");
        } catch (Exception e) {
            fallo(req, resp, e);
        }
    }
}
