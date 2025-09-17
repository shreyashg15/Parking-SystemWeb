package com.parking.servlets;

import java.io.IOException;

import com.parking.AdminDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class AdminLoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        AdminDAO dao = new AdminDAO();
        boolean ok = dao.validateAdmin(username, password);
        if (ok) {
            HttpSession session = request.getSession();
            session.setAttribute("admin", username);
            response.sendRedirect("AdminDashboardServlet");
        } else {
            response.getWriter().println("Invalid admin credentials. <a href='admin-login.html'>Try again</a>");
        }
    }
}
