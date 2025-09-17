package com.parking;

public class ParkingSpot {
    private int id;
    private String spotNumber;
    private boolean available;

    public ParkingSpot() {}

    public ParkingSpot(int id, String spotNumber, boolean available) {
        this.id = id;
        this.spotNumber = spotNumber;
        this.available = available;
    }

    // ✅ Added constructor that was missing
    public ParkingSpot(String spotNumber, boolean available) {
        this.spotNumber = spotNumber;
        this.available = available;
    }

    // Getters & setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getSpotNumber() { return spotNumber; }
    public void setSpotNumber(String spotNumber) { this.spotNumber = spotNumber; }

    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
}
