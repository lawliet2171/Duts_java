package com.uts.duts.controlador;

import com.uts.duts.dao.IMovimientoDAO;
import com.uts.duts.dao.impl.MovimientoDAO;
import com.uts.duts.modelo.Movimiento;
import com.uts.duts.modelo.Usuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;

/** CRUD de DUTS (movimientos de dinero digital) e historial con filtros. */
@WebServlet("/movimientos")
public class MovimientoServlet extends BaseServlet {

    private final IMovimientoDAO dao = new MovimientoDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Usuario u = usuario(req);
        String accion = req.getParameter("accion");
        try {
            if ("nuevo".equals(accion)) {
                vista(req, resp, "movimiento-form");
            } else if ("editar".equals(accion)) {
                Movimiento m = dao.buscarPorId(entero(req.getParameter("id"), 0));
                if (m == null || m.getUsuarioId() != u.getId() || !m.isEditable()) {
                    error(req, "El movimiento no existe o no se puede editar.");
                    redirigir(req, resp, "/movimientos");
                    return;
                }
                req.setAttribute("mov", m);
                vista(req, resp, "movimiento-form");
            } else {
                LocalDate desde = fecha(req.getParameter("desde"));
                LocalDate hasta = fecha(req.getParameter("hasta"));
                String tipo = req.getParameter("tipo");
                req.setAttribute("movimientos", dao.listarPorUsuario(u.getId(), desde, hasta, tipo));
                req.setAttribute("saldo", dao.saldo(u.getId()));
                vista(req, resp, "movimientos");
            }
        } catch (Exception e) {
            fallo(req, resp, e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Usuario u = usuario(req);
        String accion = req.getParameter("accion");
        try {
            if ("eliminar".equals(accion)) {
                if (dao.eliminar(entero(req.getParameter("id"), 0), u.getId())) {
                    exito(req, "Movimiento eliminado.");
                } else {
                    error(req, "No se pudo eliminar el movimiento.");
                }
                redirigir(req, resp, "/movimientos");
                return;
            }

            // Guardar (crear o actualizar)
            int id = entero(req.getParameter("id"), 0);
            String tipo = req.getParameter("tipo");
            BigDecimal monto = monto(req.getParameter("monto"));
            String descripcion = req.getParameter("descripcion");

            if (!"INGRESO".equals(tipo) && !"EGRESO".equals(tipo)) {
                error(req, "Tipo de movimiento inválido.");
            } else if (monto == null) {
                error(req, "El monto debe ser un número mayor que cero.");
            } else if ("EGRESO".equals(tipo) && id == 0 && dao.saldo(u.getId()).compareTo(monto) < 0) {
                error(req, "Saldo insuficiente para registrar el egreso.");
            } else {
                Movimiento m = new Movimiento(u.getId(), tipo, monto, descripcion);
                if (id == 0) {
                    dao.crear(m);
                    exito(req, "Movimiento registrado.");
                } else {
                    m.setId(id);
                    dao.actualizar(m);
                    exito(req, "Movimiento actualizado.");
                }
            }
            redirigir(req, resp, "/movimientos");
        } catch (Exception e) {
            fallo(req, resp, e);
        }
    }

    private LocalDate fecha(String s) {
        try {
            return vacio(s) ? null : LocalDate.parse(s);
        } catch (Exception e) {
            return null;
        }
    }
}
