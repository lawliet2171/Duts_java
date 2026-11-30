package com.uts.duts.controlador;

import com.uts.duts.modelo.Usuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;

/** Métodos comunes para todos los controladores. */
public abstract class BaseServlet extends HttpServlet {

    protected Usuario usuario(HttpServletRequest req) {
        return (Usuario) req.getSession().getAttribute("usuario");
    }

    protected void vista(HttpServletRequest req, HttpServletResponse resp, String nombre)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/vistas/" + nombre + ".jsp").forward(req, resp);
    }

    protected void redirigir(HttpServletRequest req, HttpServletResponse resp, String ruta) throws IOException {
        resp.sendRedirect(req.getContextPath() + ruta);
    }

    protected void exito(HttpServletRequest req, String msg) {
        req.getSession().setAttribute("msgExito", msg);
    }

    protected void error(HttpServletRequest req, String msg) {
        req.getSession().setAttribute("msgError", msg);
    }

    protected boolean vacio(String s) {
        return s == null || s.isBlank();
    }

    protected int entero(String s, int defecto) {
        try {
            return Integer.parseInt(s);
        } catch (Exception e) {
            return defecto;
        }
    }

    /** Convierte un texto a monto positivo; retorna null si no es válido. */
    protected BigDecimal monto(String s) {
        try {
            BigDecimal m = new BigDecimal(s.trim());
            return m.compareTo(BigDecimal.ZERO) > 0 ? m : null;
        } catch (Exception e) {
            return null;
        }
    }

    /** Envía al usuario a la página de error mostrando el problema. */
    protected void fallo(HttpServletRequest req, HttpServletResponse resp, Exception e)
            throws ServletException, IOException {
        log("Error en " + req.getRequestURI(), e);
        req.setAttribute("detalle", e.getMessage());
        req.getRequestDispatcher("/WEB-INF/vistas/error.jsp").forward(req, resp);
    }
}
