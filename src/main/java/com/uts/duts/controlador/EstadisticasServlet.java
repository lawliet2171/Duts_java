package com.uts.duts.controlador;

import com.uts.duts.dao.IMovimientoDAO;
import com.uts.duts.dao.impl.MovimientoDAO;
import com.uts.duts.modelo.ResumenPeriodo;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

/** DUTS promedio por semana, mes, semestre y año. */
@WebServlet("/estadisticas")
public class EstadisticasServlet extends BaseServlet {

    private final IMovimientoDAO dao = new MovimientoDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String periodo = req.getParameter("periodo");
        if (!List.of("semana", "mes", "semestre", "anio").contains(periodo)) {
            periodo = "mes";
        }
        try {
            List<ResumenPeriodo> resumen = dao.resumenPorPeriodo(usuario(req).getId(), periodo);
            BigDecimal totalIng = BigDecimal.ZERO, totalEgr = BigDecimal.ZERO;
            for (ResumenPeriodo r : resumen) {
                totalIng = totalIng.add(r.getIngresos());
                totalEgr = totalEgr.add(r.getEgresos());
            }
            BigDecimal n = BigDecimal.valueOf(Math.max(1, resumen.size()));
            req.setAttribute("periodo", periodo);
            req.setAttribute("resumen", resumen);
            req.setAttribute("promIngresos", totalIng.divide(n, 2, RoundingMode.HALF_UP));
            req.setAttribute("promEgresos", totalEgr.divide(n, 2, RoundingMode.HALF_UP));
            req.setAttribute("promNeto", totalIng.subtract(totalEgr).divide(n, 2, RoundingMode.HALF_UP));
            req.setAttribute("saldo", dao.saldo(usuario(req).getId()));
            vista(req, resp, "estadisticas");
        } catch (Exception e) {
            fallo(req, resp, e);
        }
    }
}
