package com.parking;

import java.sql.Timestamp;

public class Booking {
    private int id;
    private int userId;
    private int spotId;
    private Timestamp bookingTime;

    public Booking() {}

    public Booking(int id, int userId, int spotId, Timestamp bookingTime) {
        this.id = id; this.userId = userId; this.spotId = spotId; this.bookingTime = bookingTime;
    }

    public int getId() { return id; }
    public int getUserId() { return userId; }
    public int getSpotId() { return spotId; }
    public java.sql.Timestamp getBookingTime() { return bookingTime; }
}
