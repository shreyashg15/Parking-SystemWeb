package com.parking.servlets;

import java.io.IOException;
import java.util.List;

import com.parking.Booking;
import com.parking.BookingDAO;
import com.parking.ParkingSpot;
import com.parking.ParkingSpotDAO;
import com.parking.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class UserDashboardServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.html");
            return;
        }
        User user = (User) session.getAttribute("user");

        ParkingSpotDAO spotDAO = new ParkingSpotDAO();
        BookingDAO bookingDAO = new BookingDAO();

        List<ParkingSpot> spots = spotDAO.getAllSpots();
        List<Booking> userBookings = bookingDAO.getBookingsByUserId(user.getId());

        request.setAttribute("spots", spots);
        request.setAttribute("bookings", userBookings);
        request.getRequestDispatcher("user-dashboard.jsp").forward(request, response);
    }
}
