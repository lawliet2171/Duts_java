package com.uts.duts.controlador;

import com.uts.duts.dao.IUsuarioDAO;
import com.uts.duts.dao.impl.UsuarioDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/ranking")
public class RankingServlet extends BaseServlet {

    private final IUsuarioDAO dao = new UsuarioDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            req.setAttribute("ranking", dao.ranking(10));
            vista(req, resp, "ranking");
        } catch (Exception e) {
            fallo(req, resp, e);
        }
    }
}
