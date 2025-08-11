package com.darwinruiz.shoplite.controllers;

import com.darwinruiz.shoplite.models.User;
import com.darwinruiz.shoplite.repositories.UserRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.Optional;

@WebServlet("/auth/login")
public class LoginServlet extends HttpServlet {
    
    private final UserRepository users = new UserRepository();
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String email = req.getParameter("email");
        String pass = req.getParameter("password");
        
        Optional<User> u = users.findByEmail(email);
        
        // Si credenciales válidas
        if (u.isPresent() && pass.equals(u.get().getPassword())) {
            // Invalidar sesión previa
            HttpSession oldSession = req.getSession(false);
            if (oldSession != null) {
                oldSession.invalidate();
            }
            
            // Crear nueva sesión y setear: auth=true, userEmail, role, maxInactiveInterval
            HttpSession newSession = req.getSession(true);
            newSession.setAttribute("auth", true);
            newSession.setAttribute("userEmail", u.get().getEmail());
            newSession.setAttribute("role", u.get().getRole());
            newSession.setMaxInactiveInterval(30 * 60); // 30 min
            
            // Redirigir a /home
            resp.sendRedirect(req.getContextPath() + "/home");
        } else {
            // Si credenciales inválidas → redirect a login.jsp?err=1
            resp.sendRedirect(req.getContextPath() + "/login.jsp?err=1");
        }
    }
}
