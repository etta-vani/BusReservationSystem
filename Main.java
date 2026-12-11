package com.etta.bus;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final BusDAO busDAO = new BusDAO();
    private static final BookingDAO bookingDAO = new BookingDAO();

    public static void main(String[] args) {
        System.out.println("================================");
        System.out.println("     BUS RESERVATION SYSTEM");
        System.out.println("================================");
        while (true) {
            System.out.println("\n1. Search buses");
            System.out.println("2. Book ticket");
            System.out.println("3. View booking");
            System.out.println("4. Cancel booking");
            System.out.println("5. Exit");
            int choice = readInt("Enter choice: ");
            try {
                switch (choice) {
                    case 1 -> searchBuses();
                    case 2 -> bookTicket();
                    case 3 -> viewBooking();
                    case 4 -> cancelBooking();
                    case 5 -> { System.out.println("Thank you for using the system."); return; }
                    default -> System.out.println("Invalid choice. Try again.");
                }
            } catch (SQLException ex) {
                System.out.println("Database error: " + ex.getMessage());
            } catch (IllegalArgumentException ex) {
                System.out.println("Invalid input: " + ex.getMessage());
            }
        }
    }

    private static List<Bus> searchBuses() throws SQLException {
        String source = readText("From: ");
        String destination = readText("To: ");
        LocalDate date = readDate("Journey date (YYYY-MM-DD): ");
        List<Bus> buses = busDAO.searchBuses(source, destination, date);
        if (buses.isEmpty()) {
            System.out.println("No buses found for this route and date.");
        } else {
            System.out.printf("%-4s %-18s %-14s %-14s %-12s %-10s %-8s %s%n",
                    "ID", "BUS", "FROM", "TO", "DATE", "TIME", "SEATS", "FARE");
            for (Bus bus : buses) System.out.println(bus);
        }
        return buses;
    }

    private static void bookTicket() throws SQLException {
        searchBuses();
        int busId = readInt("Enter Bus ID to book: ");
        String name = readText("Passenger name: ");
        int age = readInt("Age: ");
        String phone = readText("Phone number: ");
        int seats = readInt("Number of seats: ");
        if (age < 1 || age > 120) { System.out.println("Enter a valid age."); return; }
        if (!phone.matches("[0-9]{10,15}")) { System.out.println("Enter a valid 10-15 digit phone number."); return; }
        int bookingId = bookingDAO.bookTicket(name, age, phone, busId, seats);
        System.out.println("Ticket booked successfully. Your booking ID is: " + bookingId);
        bookingDAO.printBooking(bookingId, phone);
    }

    private static void viewBooking() throws SQLException {
        int id = readInt("Booking ID: ");
        String phone = readText("Phone number used for booking: ");
        bookingDAO.printBooking(id, phone);
    }

    private static void cancelBooking() throws SQLException {
        int id = readInt("Booking ID: ");
        String phone = readText("Phone number used for booking: ");
        if (bookingDAO.cancelBooking(id, phone)) System.out.println("Booking cancelled successfully.");
        else System.out.println("Booking not found or already cancelled.");
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        try { return Integer.parseInt(sc.nextLine().trim()); }
        catch (NumberFormatException ex) { throw new IllegalArgumentException("Please enter a number."); }
    }
    private static String readText(String prompt) {
        System.out.print(prompt);
        String value = sc.nextLine().trim();
        if (value.isEmpty()) throw new IllegalArgumentException("This field cannot be empty.");
        return value;
    }
    private static LocalDate readDate(String prompt) {
        try { return LocalDate.parse(readText(prompt)); }
        catch (DateTimeParseException ex) { throw new IllegalArgumentException("Use YYYY-MM-DD format."); }
    }
}
