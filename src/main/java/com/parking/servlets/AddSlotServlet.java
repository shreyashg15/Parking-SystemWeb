package com.parking.servlets;

import java.io.IOException;

import com.parking.ParkingSpot;
import com.parking.ParkingSpotDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class AddSlotServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("admin") == null) {
            response.sendRedirect("admin-login.html");
            return;
        }

        String spotNumber = request.getParameter("spotNumber");
        ParkingSpot p = new ParkingSpot(0, spotNumber, true);
        new ParkingSpotDAO().addSpot(p);

        response.sendRedirect("AdminDashboardServlet");
    }
}
