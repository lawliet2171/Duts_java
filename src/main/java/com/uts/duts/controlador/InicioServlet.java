package com.uts.duts.controlador;

import com.uts.duts.dao.IEventoDAO;
import com.uts.duts.dao.IInscripcionDAO;
import com.uts.duts.dao.IMovimientoDAO;
import com.uts.duts.dao.impl.EventoDAO;
import com.uts.duts.dao.impl.InscripcionDAO;
import com.uts.duts.dao.impl.MovimientoDAO;
import com.uts.duts.modelo.Movimiento;
import com.uts.duts.modelo.Usuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/** Dashboard: resumen de la cuenta al ingresar. */
@WebServlet("/inicio")
public class InicioServlet extends BaseServlet {

    private final IMovimientoDAO movimientoDAO = new MovimientoDAO();
    private final IEventoDAO eventoDAO = new EventoDAO();
    private final IInscripcionDAO inscripcionDAO = new InscripcionDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Usuario u = usuario(req);
        try {
            List<Movimiento> movs = movimientoDAO.listarPorUsuario(u.getId(), null, null, null);
            req.setAttribute("saldo", movimientoDAO.saldo(u.getId()));
            req.setAttribute("ultimos", movs.subList(0, Math.min(5, movs.size())));
            req.setAttribute("totalMovimientos", movs.size());
            req.setAttribute("misEventos", inscripcionDAO.eventosDeUsuario(u.getId()).size());
            req.setAttribute("eventosDuts", eventoDAO.listar(null, true));
            vista(req, resp, "inicio");
        } catch (Exception e) {
            fallo(req, resp, e);
        }
    }
}
