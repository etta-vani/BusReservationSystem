package com.etta.bus;

import java.math.BigDecimal;
import java.sql.*;

public class BookingDAO {
    public int bookTicket(String passengerName, int age, String phone, int busId, int seats) throws SQLException {
        String lockSql = "SELECT available_seats, fare FROM buses WHERE bus_id=? FOR UPDATE";
        String updateSql = "UPDATE buses SET available_seats=available_seats-? WHERE bus_id=? AND available_seats>=?";
        String insertSql = "INSERT INTO bookings(passenger_name,age,phone,bus_id,seats_booked,total_amount) VALUES(?,?,?,?,?,?)";

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);
            try {
                int available;
                BigDecimal fare;
                try (PreparedStatement ps = con.prepareStatement(lockSql)) {
                    ps.setInt(1, busId);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) throw new SQLException("Bus not found.");
                        available = rs.getInt("available_seats");
                        fare = rs.getBigDecimal("fare");
                    }
                }
                if (seats <= 0 || seats > available) throw new SQLException("Not enough seats available.");
                try (PreparedStatement ps = con.prepareStatement(updateSql)) {
                    ps.setInt(1, seats); ps.setInt(2, busId); ps.setInt(3, seats);
                    if (ps.executeUpdate() != 1) throw new SQLException("Seat availability changed. Please try again.");
                }
                BigDecimal total = fare.multiply(BigDecimal.valueOf(seats));
                int bookingId;
                try (PreparedStatement ps = con.prepareStatement(insertSql, Statement.RETURN_GENERATED_KEYS)) {
                    ps.setString(1, passengerName); ps.setInt(2, age); ps.setString(3, phone);
                    ps.setInt(4, busId); ps.setInt(5, seats); ps.setBigDecimal(6, total);
                    ps.executeUpdate();
                    try (ResultSet keys = ps.getGeneratedKeys()) {
                        if (!keys.next()) throw new SQLException("Could not create booking.");
                        bookingId = keys.getInt(1);
                    }
                }
                con.commit();
                return bookingId;
            } catch (SQLException | RuntimeException ex) {
                con.rollback();
                throw ex;
            } finally {
                con.setAutoCommit(true);
            }
        }
    }

    public boolean cancelBooking(int bookingId, String phone) throws SQLException {
        String findSql = "SELECT bus_id,seats_booked,status FROM bookings WHERE booking_id=? AND phone=? FOR UPDATE";
        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);
            try {
                int busId, seats;
                try (PreparedStatement ps = con.prepareStatement(findSql)) {
                    ps.setInt(1, bookingId); ps.setString(2, phone);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next() || !"CONFIRMED".equals(rs.getString("status"))) {
                            con.rollback(); return false;
                        }
                        busId = rs.getInt("bus_id"); seats = rs.getInt("seats_booked");
                    }
                }
                try (PreparedStatement ps = con.prepareStatement("UPDATE bookings SET status='CANCELLED' WHERE booking_id=?")) {
                    ps.setInt(1, bookingId); ps.executeUpdate();
                }
                try (PreparedStatement ps = con.prepareStatement("UPDATE buses SET available_seats=available_seats+? WHERE bus_id=?")) {
                    ps.setInt(1, seats); ps.setInt(2, busId); ps.executeUpdate();
                }
                con.commit();
                return true;
            } catch (SQLException ex) {
                con.rollback(); throw ex;
            } finally {
                con.setAutoCommit(true);
            }
        }
    }

    public void printBooking(int bookingId, String phone) throws SQLException {
        String sql = "SELECT b.booking_id,b.passenger_name,b.age,b.phone,s.bus_name,s.source,s.destination,s.journey_date,s.departure_time,b.seats_booked,b.total_amount,b.status " +
                     "FROM bookings b JOIN buses s ON b.bus_id=s.bus_id WHERE b.booking_id=? AND b.phone=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, bookingId); ps.setString(2, phone);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) { System.out.println("Booking not found."); return; }
                System.out.println("\n========== BOOKING DETAILS ==========");
                System.out.println("Booking ID : " + rs.getInt("booking_id"));
                System.out.println("Passenger  : " + rs.getString("passenger_name"));
                System.out.println("Bus        : " + rs.getString("bus_name"));
                System.out.println("Route      : " + rs.getString("source") + " to " + rs.getString("destination"));
                System.out.println("Date/Time  : " + rs.getDate("journey_date") + " " + rs.getTime("departure_time"));
                System.out.println("Seats      : " + rs.getInt("seats_booked"));
                System.out.println("Amount     : Rs. " + rs.getBigDecimal("total_amount"));
                System.out.println("Status     : " + rs.getString("status"));
                System.out.println("=====================================");
            }
        }
    }
}
