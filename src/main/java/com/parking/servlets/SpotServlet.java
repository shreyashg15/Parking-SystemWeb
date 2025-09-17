package com.parking.servlets;

import java.io.IOException;

import com.parking.ParkingSpot;
import com.parking.ParkingSpotDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class SpotServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String spotNumber = request.getParameter("spotNumber");

        ParkingSpotDAO dao = new ParkingSpotDAO();
        ParkingSpot spot = new ParkingSpot(spotNumber, true); // ✅ now valid
        dao.addSpot(spot);

        response.sendRedirect("spots.html");
    }
}
