package com.darwinruiz.shoplite.filters;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebFilter("/admin")
public class AdminFilter implements Filter {
    
    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest r = (HttpServletRequest) req;
        HttpServletResponse p = (HttpServletResponse) res;
        
        // Requisito: validar sesión existente y atributo "role" con valor "ADMIN"
        HttpSession session = r.getSession(false);
        if (session == null || session.getAttribute("auth") == null || 
            !(Boolean) session.getAttribute("auth")) {
            // No hay sesión válida, redirigir a login
            p.sendRedirect(r.getContextPath() + "/login.jsp");
            return;
        }
        
        Object role = session.getAttribute("role");
        if (role == null || !"ADMIN".equals(role.toString())) {
            // Si no cumple, hacer forward a /403.jsp
            RequestDispatcher dispatcher = r.getRequestDispatcher("/403.jsp");
            dispatcher.forward(req, res);
            return;
        }
        
        // Si cumple, continuar
        chain.doFilter(req, res);
    }
}
