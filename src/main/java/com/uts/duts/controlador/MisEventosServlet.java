package com.uts.duts.controlador;

import com.uts.duts.dao.IInscripcionDAO;
import com.uts.duts.dao.impl.InscripcionDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/mis-eventos")
public class MisEventosServlet extends BaseServlet {

    private final IInscripcionDAO dao = new InscripcionDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            req.setAttribute("eventos", dao.eventosDeUsuario(usuario(req).getId()));
            vista(req, resp, "mis-eventos");
        } catch (Exception e) {
            fallo(req, resp, e);
        }
    }
}
