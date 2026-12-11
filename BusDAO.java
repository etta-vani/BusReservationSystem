package com.etta.bus;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BusDAO {
    public List<Bus> searchBuses(String source, String destination, LocalDate date) throws SQLException {
        String sql = "SELECT * FROM buses WHERE LOWER(source)=LOWER(?) AND LOWER(destination)=LOWER(?) AND journey_date=? ORDER BY departure_time";
        List<Bus> buses = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, source.trim());
            ps.setString(2, destination.trim());
            ps.setDate(3, Date.valueOf(date));
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    buses.add(new Bus(rs.getInt("bus_id"), rs.getString("bus_name"),
                            rs.getString("source"), rs.getString("destination"),
                            rs.getDate("journey_date").toLocalDate(),
                            rs.getTime("departure_time").toLocalTime(),
                            rs.getInt("available_seats"), rs.getBigDecimal("fare")));
                }
            }
        }
        return buses;
    }

    public Bus findById(Connection con, int busId) throws SQLException {
        String sql = "SELECT * FROM buses WHERE bus_id=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, busId);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;
                return new Bus(rs.getInt("bus_id"), rs.getString("bus_name"),
                        rs.getString("source"), rs.getString("destination"),
                        rs.getDate("journey_date").toLocalDate(),
                        rs.getTime("departure_time").toLocalTime(),
                        rs.getInt("available_seats"), rs.getBigDecimal("fare"));
            }
        }
    }
}
