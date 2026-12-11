# Bus Reservation System (Java + JDBC + MySQL)

A console-based Java project suitable for a student GitHub portfolio. It supports bus search, ticket booking, booking lookup, and cancellation.

## Tech stack
- Java 17
- JDBC
- MySQL
- Maven
- PreparedStatement for database operations
- Transactions (`commit` / `rollback`) for booking and cancellation

## Features
1. Search buses by source, destination, and journey date.
2. Display departure time, fare, and available seats.
3. Book one or more seats.
4. Calculate the total fare automatically.
5. Generate a booking ID and display ticket details.
6. View a booking using booking ID and registered phone number.
7. Cancel a confirmed booking and restore the seats.
8. Prevent overbooking by locking the bus row during booking.

