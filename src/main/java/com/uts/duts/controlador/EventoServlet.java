package com.uts.duts.controlador;

import com.uts.duts.dao.IEventoDAO;
import com.uts.duts.dao.IInscripcionDAO;
import com.uts.duts.dao.impl.EventoDAO;
import com.uts.duts.dao.impl.InscripcionDAO;
import com.uts.duts.modelo.Evento;
import com.uts.duts.modelo.Usuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Eventos UTS: listado, búsqueda, eventos con DUTS, inscripción/baja
 * y CRUD (solo administrador).
 */
@WebServlet("/eventos")
public class EventoServlet extends BaseServlet {

    private final IEventoDAO eventoDAO = new EventoDAO();
    private final IInscripcionDAO inscripcionDAO = new InscripcionDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Usuario u = usuario(req);
        String accion = req.getParameter("accion");
        try {
            if (("nuevo".equals(accion) || "editar".equals(accion) || "inscritos".equals(accion)) && !u.isAdmin()) {
                error(req, "Solo el administrador puede hacer esta acción.");
                redirigir(req, resp, "/eventos");
                return;
            }
            if ("nuevo".equals(accion)) {
                vista(req, resp, "evento-form");
            } else if ("editar".equals(accion)) {
                req.setAttribute("evento", eventoDAO.buscarPorId(entero(req.getParameter("id"), 0)));
                vista(req, resp, "evento-form");
            } else if ("inscritos".equals(accion)) {
                int id = entero(req.getParameter("id"), 0);
                req.setAttribute("evento", eventoDAO.buscarPorId(id));
                req.setAttribute("inscritos", inscripcionDAO.inscritosDeEvento(id));
                vista(req, resp, "inscritos");
            } else {
                boolean soloDuts = "1".equals(req.getParameter("duts"));
                req.setAttribute("eventos", eventoDAO.listar(req.getParameter("q"), soloDuts));
                req.setAttribute("misIds", inscripcionDAO.idsEventosDeUsuario(u.getId()));
                req.setAttribute("soloDuts", soloDuts);
                vista(req, resp, "eventos");
            }
        } catch (Exception e) {
            fallo(req, resp, e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Usuario u = usuario(req);
        String accion = req.getParameter("accion");
        int id = entero(req.getParameter("id"), 0);
        String volver = req.getParameter("volver");
        if (vacio(volver) || !volver.startsWith("/") || volver.startsWith("//")) {
            volver = "/eventos";
        }
        try {
            switch (accion == null ? "" : accion) {
                case "inscribir": {
                    Evento e = eventoDAO.buscarPorId(id);
                    if (e == null) {
                        error(req, "El evento no existe.");
                    } else if (inscripcionDAO.estaInscrito(u.getId(), id)) {
                        error(req, "Ya estás inscrito en este evento.");
                    } else if (e.getCuposDisponibles() <= 0) {
                        error(req, "El evento no tiene cupos disponibles.");
                    } else {
                        inscripcionDAO.inscribir(u.getId(), id);
                        exito(req, "Te inscribiste en " + e.getNombre() + ".");
                    }
                    break;
                }
                case "baja":
                    if (inscripcionDAO.darDeBaja(u.getId(), id)) {
                        exito(req, "Te diste de baja del evento.");
                    } else {
                        error(req, "No se pudo dar de baja (puede que ya se haya registrado tu asistencia).");
                    }
                    break;
                case "guardar":
                    if (!u.isAdmin()) { error(req, "Acción no permitida."); break; }
                    guardar(req, id);
                    volver = "/eventos";
                    break;
                case "eliminar":
                    if (!u.isAdmin()) { error(req, "Acción no permitida."); break; }
                    eventoDAO.eliminar(id);
                    exito(req, "Evento eliminado.");
                    break;
                case "asistencia":
                    if (!u.isAdmin()) { error(req, "Acción no permitida."); break; }
                    if (inscripcionDAO.confirmarAsistencia(entero(req.getParameter("inscripcionId"), 0))) {
                        exito(req, "Asistencia confirmada y DUTS entregados.");
                    } else {
                        error(req, "La asistencia ya estaba confirmada.");
                    }
                    volver = "/eventos?accion=inscritos&id=" + id;
                    break;
                default:
                    error(req, "Acción desconocida.");
            }
            redirigir(req, resp, volver);
        } catch (Exception e) {
            fallo(req, resp, e);
        }
    }

    private void guardar(HttpServletRequest req, int id) throws Exception {
        String nombre = req.getParameter("nombre");
        String fecha = req.getParameter("fecha");
        int cupos = entero(req.getParameter("cupos"), -1);
        BigDecimal recompensa;
        try {
            recompensa = vacio(req.getParameter("recompensa")) ? BigDecimal.ZERO : new BigDecimal(req.getParameter("recompensa"));
        } catch (NumberFormatException ex) {
            recompensa = null;
        }

        if (vacio(nombre) || vacio(fecha)) {
            error(req, "Nombre y fecha son obligatorios.");
            return;
        }
        if (cupos <= 0) {
            error(req, "Los cupos deben ser mayores que cero.");
            return;
        }
        if (recompensa == null || recompensa.compareTo(BigDecimal.ZERO) < 0) {
            error(req, "La recompensa debe ser un número mayor o igual a cero.");
            return;
        }
        Evento e = new Evento();
        e.setId(id);
        e.setNombre(nombre.trim());
        e.setDescripcion(req.getParameter("descripcion"));
        e.setLugar(req.getParameter("lugar"));
        e.setFecha(LocalDateTime.parse(fecha));
        e.setCupos(cupos);
        e.setRecompensaDuts(recompensa);
        if (id == 0) {
            eventoDAO.crear(e);
            exito(req, "Evento creado.");
        } else {
            eventoDAO.actualizar(e);
            exito(req, "Evento actualizado.");
        }
    }
}
