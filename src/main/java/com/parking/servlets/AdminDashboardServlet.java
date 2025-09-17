package com.parking.servlets;

import java.io.IOException;
import java.util.List;

import com.parking.Booking;
import com.parking.BookingDAO;
import com.parking.ParkingSpot;
import com.parking.ParkingSpotDAO;
import com.parking.User;
import com.parking.UserDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class AdminDashboardServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("admin") == null) {
            response.sendRedirect("admin-login.html");
            return;
        }

        ParkingSpotDAO spotDAO = new ParkingSpotDAO();
        UserDAO userDAO = new UserDAO();
        BookingDAO bookingDAO = new BookingDAO();

        List<ParkingSpot> spots = spotDAO.getAllSpots();
        List<User> users = userDAO.getAllUsers();
        List<Booking> bookings = bookingDAO.getAllBookings();

        request.setAttribute("spots", spots);
        request.setAttribute("users", users);
        request.setAttribute("bookings", bookings);

        request.getRequestDispatcher("admin-dashboard.jsp").forward(request, response);
    }
}
