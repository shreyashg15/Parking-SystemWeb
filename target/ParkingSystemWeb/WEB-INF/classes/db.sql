CREATE DATABASE IF NOT EXISTS parkingdb;
USE parkingdb;

-- Drop old tables if exist
DROP TABLE IF EXISTS bookings;
DROP TABLE IF EXISTS parking_spots;
DROP TABLE IF EXISTS users;
DROP TABLE IF EXISTS admins;

-- Users table
CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    phone VARCHAR(30) NOT NULL,
    email VARCHAR(150) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL
);

-- Admins table
CREATE TABLE admins (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL
);

-- Parking spots
CREATE TABLE parking_spots (
    id INT AUTO_INCREMENT PRIMARY KEY,
    spot_number VARCHAR(50) NOT NULL UNIQUE,
    is_available BOOLEAN NOT NULL DEFAULT TRUE
);

-- Bookings table
CREATE TABLE bookings (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    spot_id INT NOT NULL,
    booking_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_booking_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    CONSTRAINT fk_booking_spot FOREIGN KEY (spot_id) REFERENCES parking_spots(id) ON DELETE CASCADE
);

-- Seed admin
INSERT INTO admins (username, password) VALUES ('admin', 'admin123');

-- Sample users
INSERT INTO users (name, phone, email, password) VALUES
('Alice', '9876543210', 'alice@example.com', 'alice123'),
('Bob', '9876500000', 'bob@example.com', 'bob123');

-- Sample parking spots
INSERT INTO parking_spots (spot_number, is_available) VALUES
('A1', TRUE), ('A2', TRUE), ('B1', TRUE), ('B2', TRUE), ('C1', TRUE);

-- Example booking (Alice books A1)
INSERT INTO bookings (user_id, spot_id, booking_time) VALUES (1, 1, NOW());
UPDATE parking_spots SET is_available = FALSE WHERE id = 1;
use parkingdb;
select * from users;