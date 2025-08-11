package com.darwinruiz.shoplite.controllers;

import com.darwinruiz.shoplite.models.Product;
import com.darwinruiz.shoplite.repositories.ProductRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/admin")
public class AdminServlet extends HttpServlet {
    
    private final ProductRepository repo = new ProductRepository();
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            req.getRequestDispatcher("/admin.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new IOException(e);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        // Leer name y price del formulario
        String name = req.getParameter("name");
        String priceParam = req.getParameter("price");
        
        // Validar: nombre no vacío, precio > 0
        if (name == null || name.trim().isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/admin?err=1");
            return;
        }
        
        try {
            double price = Double.parseDouble(priceParam);
            if (price <= 0) {
                resp.sendRedirect(req.getContextPath() + "/admin?err=1");
                return;
            }
            
            // Generar id con repo.nextId(), crear y guardar en repo
            long newId = repo.nextId();
            Product newProduct = new Product(newId, name.trim(), price);
            repo.add(newProduct);
            
            // Redirigir a /home si es válido
            resp.sendRedirect(req.getContextPath() + "/home");
            
        } catch (NumberFormatException e) {
            // Si no es válido, regresar a /admin?err=1
            resp.sendRedirect(req.getContextPath() + "/admin?err=1");
        }
    }
}