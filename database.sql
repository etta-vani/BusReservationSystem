CREATE DATABASE IF NOT EXISTS bus_reservation;
USE bus_reservation;

CREATE TABLE IF NOT EXISTS buses (
    bus_id INT PRIMARY KEY AUTO_INCREMENT,
    bus_name VARCHAR(100) NOT NULL,
    source VARCHAR(80) NOT NULL,
    destination VARCHAR(80) NOT NULL,
    journey_date DATE NOT NULL,
    departure_time TIME NOT NULL,
    total_seats INT NOT NULL,
    available_seats INT NOT NULL,
    fare DECIMAL(10,2) NOT NULL
);

CREATE TABLE IF NOT EXISTS bookings (
    booking_id INT PRIMARY KEY AUTO_INCREMENT,
    passenger_name VARCHAR(100) NOT NULL,
    age INT NOT NULL,
    phone VARCHAR(15) NOT NULL,
    bus_id INT NOT NULL,
    seats_booked INT NOT NULL,
    total_amount DECIMAL(10,2) NOT NULL,
    booking_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status VARCHAR(20) DEFAULT 'CONFIRMED',
    CONSTRAINT fk_booking_bus FOREIGN KEY (bus_id) REFERENCES buses(bus_id)
);

INSERT INTO buses (bus_name, source, destination, journey_date, departure_time, total_seats, available_seats, fare)
VALUES
('Orange Travels', 'Hyderabad', 'Bengaluru', '2027-01-15', '21:00:00', 40, 40, 850.00),
('VRL Travels', 'Hyderabad', 'Vijayawada', '2027-01-15', '08:30:00', 36, 36, 550.00),
('Kaveri Travels', 'Hyderabad', 'Chennai', '2027-01-16', '19:45:00', 40, 40, 950.00);
