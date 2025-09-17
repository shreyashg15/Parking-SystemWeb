package com.parking;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class BookingDAO {

    // Existing: Add booking via Booking object
    public void addBooking(Booking booking) {
        String sql = "INSERT INTO bookings (user_id, spot_id, booking_time) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, booking.getUserId());
            ps.setInt(2, booking.getSpotId());
            ps.setTimestamp(3, booking.getBookingTime());
            ps.executeUpdate();

            new ParkingSpotDAO().updateAvailability(booking.getSpotId(), false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ New: Book spot directly from userId + spotId (used in BookingServlet)
    public boolean bookSpot(int userId, int spotId) {
        String sql = "INSERT INTO bookings (user_id, spot_id, booking_time) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, spotId);
            ps.setTimestamp(3, new Timestamp(System.currentTimeMillis()));
            ps.executeUpdate();

            // Update spot availability
            new ParkingSpotDAO().updateAvailability(spotId, false);

            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get all bookings
    public List<Booking> getAllBookings() {
        List<Booking> bookings = new ArrayList<>();
        String sql = "SELECT * FROM bookings";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                bookings.add(new Booking(
                        rs.getInt("id"),
                        rs.getInt("user_id"),
                        rs.getInt("spot_id"),
                        rs.getTimestamp("booking_time")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return bookings;
    }

    // Get bookings for a specific user
    public List<Booking> getBookingsByUserId(int userId) {
        List<Booking> bookings = new ArrayList<>();
        String sql = "SELECT * FROM bookings WHERE user_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    bookings.add(new Booking(
                            rs.getInt("id"),
                            rs.getInt("user_id"),
                            rs.getInt("spot_id"),
                            rs.getTimestamp("booking_time")
                    ));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return bookings;
    }

    // Cancel booking + free the spot
public void cancelBookingByUserAndSpot(int userId, int spotId) {
    String sql = "DELETE FROM bookings WHERE user_id=? AND spot_id=?";
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, userId);
        ps.setInt(2, spotId);
        int rows = ps.executeUpdate();
        if (rows > 0) {
            // Make spot available again
            new ParkingSpotDAO().updateAvailability(spotId, true);
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
}

}
