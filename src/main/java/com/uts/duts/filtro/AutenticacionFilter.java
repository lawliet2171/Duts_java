package com.uts.duts.filtro;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/** Impide entrar a las páginas internas sin haber iniciado sesión. */
@WebFilter("/*")
public class AutenticacionFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        req.setCharacterEncoding("UTF-8");

        String ruta = req.getRequestURI().substring(req.getContextPath().length());
        boolean publica = ruta.equals("/") || ruta.equals("/index.jsp") || ruta.startsWith("/login")
                || ruta.startsWith("/registro") || ruta.startsWith("/css/");
        boolean logueado = req.getSession(false) != null && req.getSession().getAttribute("usuario") != null;

        if (publica || logueado) {
            chain.doFilter(request, response);
        } else {
            resp.sendRedirect(req.getContextPath() + "/login");
        }
    }
}
