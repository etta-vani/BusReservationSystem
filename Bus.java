package com.etta.bus;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

public class Bus {
    private final int id;
    private final String name, source, destination;
    private final LocalDate date;
    private final LocalTime departure;
    private final int availableSeats;
    private final BigDecimal fare;

    public Bus(int id, String name, String source, String destination, LocalDate date,
               LocalTime departure, int availableSeats, BigDecimal fare) {
        this.id = id; this.name = name; this.source = source; this.destination = destination;
        this.date = date; this.departure = departure; this.availableSeats = availableSeats; this.fare = fare;
    }
    public int getId() { return id; }
    public String getName() { return name; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public LocalDate getDate() { return date; }
    public LocalTime getDeparture() { return departure; }
    public int getAvailableSeats() { return availableSeats; }
    public BigDecimal getFare() { return fare; }

    @Override public String toString() {
        return String.format("%-4d %-18s %-14s %-14s %-12s %-10s %-8d Rs. %s",
                id, name, source, destination, date, departure, availableSeats, fare);
    }
}
