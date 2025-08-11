package com.darwinruiz.shoplite.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/auth/logout")
public class LogoutServlet extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        // Si existe sesión, invalidarla
        HttpSession session = req.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        
        // Luego redirect a index.jsp?bye=1
        resp.sendRedirect(req.getContextPath() + "/index.jsp?bye=1");
    }
}