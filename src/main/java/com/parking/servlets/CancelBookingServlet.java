package com.parking.servlets;

import java.io.IOException;

import com.parking.BookingDAO;
import com.parking.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class CancelBookingServlet extends HttpServlet {
    private BookingDAO bookingDAO;

    @Override
    public void init() {
        bookingDAO = new BookingDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        if (user == null) {
            response.sendRedirect("login.html");
            return;
        }

        int spotId = Integer.parseInt(request.getParameter("spotId"));

        // ✅ cancel booking using userId + spotId
        bookingDAO.cancelBookingByUserAndSpot(user.getId(), spotId);

        response.sendRedirect("user-dashboard.jsp");
    }
}
