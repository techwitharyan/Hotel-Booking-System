CREATE DATABASE IF NOT EXISTS hotel_booking;
USE hotel_booking;
CREATE TABLE IF NOT EXISTS bookings (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    room_type VARCHAR(50),
    check_in DATE,
    check_out DATE
);