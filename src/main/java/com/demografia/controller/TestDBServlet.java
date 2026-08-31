package com.demografia.controller;

import java.io.IOException;
import java.sql.Connection;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.demografia.config.Conexion;

@WebServlet("/testdb")
public class TestDBServlet extends HttpServlet {
    
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        
        try {
            Connection conn = Conexion.getConnection();
            
            if (conn != null) {
                resp.getWriter().println("¡Conexión con la DB exitosa!");
                conn.close();
            } else {
                resp.getWriter().println("No se pudo conectar con la DB.");
            }
        } catch (Exception e) {
            resp.getWriter().println("Error al intentar conectar: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

