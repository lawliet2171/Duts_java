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
import java.math.BigDecimal;

/** Enviar DUTS a otro usuario. */
@WebServlet("/enviar")
public class EnviarServlet extends BaseServlet {

    private final IMovimientoDAO movimientoDAO = new MovimientoDAO();
    private final IUsuarioDAO usuarioDAO = new UsuarioDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            req.setAttribute("saldo", movimientoDAO.saldo(usuario(req).getId()));
            vista(req, resp, "enviar");
        } catch (Exception e) {
            fallo(req, resp, e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Usuario u = usuario(req);
        String destino = req.getParameter("destino");
        BigDecimal monto = monto(req.getParameter("monto"));
        String nota = req.getParameter("nota");
        try {
            Usuario receptor = vacio(destino) ? null : usuarioDAO.buscarPorCorreoOCodigo(destino.trim());
            if (receptor == null) {
                error(req, "No existe un usuario con ese correo o código.");
            } else if (receptor.getId() == u.getId()) {
                error(req, "No puedes enviarte DUTS a ti mismo.");
            } else if (monto == null) {
                error(req, "El monto debe ser mayor que cero.");
            } else {
                String desc = (vacio(nota) ? "Transferencia" : nota.trim());
                boolean ok = movimientoDAO.transferir(u.getId(), receptor.getId(), monto,
                        desc + " (" + u.getNombre() + " → " + receptor.getNombre() + ")");
                if (ok) {
                    exito(req, "Enviaste " + monto + " DUTS a " + receptor.getNombre() + ".");
                } else {
                    error(req, "Saldo insuficiente.");
                }
            }
            redirigir(req, resp, "/enviar");
        } catch (Exception e) {
            fallo(req, resp, e);
        }
    }
}
