package com.parking.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import com.parking.BookingDAO;
import com.parking.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/BookSpotServlet")   // ✅ must match your JSP form action
public class BookSpotServlet extends HttpServlet {

    private BookingDAO bookingDAO;

    @Override
    public void init() {
        bookingDAO = new BookingDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            out.println("<h3>You must be logged in to book a spot.</h3>");
            out.println("<a href='login.html'>Go to Login</a>");
            return;
        }

        User user = (User) session.getAttribute("user");

        try {
            int spotId = Integer.parseInt(request.getParameter("spotId"));

            boolean success = bookingDAO.bookSpot(user.getId(), spotId);

            if (success) {
                response.sendRedirect("user-dashboard.jsp");  // ✅ redirect instead of printing HTML
            } else {
                out.println("<h3>❌ Booking failed. Spot may already be booked.</h3>");
                out.println("<a href='user-dashboard.jsp'>Try Again</a>");
            }

        } catch (NumberFormatException e) {
            out.println("<h3>❌ Invalid spot ID.</h3>");
            out.println("<a href='user-dashboard.jsp'>Back</a>");
        } catch (Exception e) {
            e.printStackTrace();
            out.println("<h3>❌ Error while booking. Please try again later.</h3>");
            out.println("<a href='user-dashboard.jsp'>Back</a>");
        }
    }
}
