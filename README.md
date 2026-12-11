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

## Setup
1. Install JDK 17, Maven, and MySQL.
2. Open MySQL Workbench or the MySQL command line.
3. Run `database.sql` to create the database, tables, and sample buses.
4. Open `src/main/java/com/etta/bus/DBConnection.java`.
5. Replace `YOUR_MYSQL_PASSWORD` with your local MySQL password. Keep real passwords out of GitHub.
6. Open the project folder in IntelliJ IDEA as a Maven project.
7. Run `com.etta.bus.Main`.

## Sample search
- From: Hyderabad
- To: Bengaluru
- Journey date: 2027-01-15

The sample database contains three buses. Use one of those exact routes and dates to test.

## Project structure
```text
BusReservationSystem/
├── pom.xml
├── database.sql
├── README.md
└── src/main/java/com/etta/bus/
    ├── DBConnection.java
    ├── Bus.java
    ├── BusDAO.java
    ├── BookingDAO.java
    └── Main.java
```

## Important GitHub note
Do not upload your actual database password. For a public repository, use environment variables or a local configuration file excluded through `.gitignore`.

## Possible future improvements
- Admin login and bus management
- Seat-number selection
- Payment integration (mock payment for a college project)
- GUI using Java Swing or a web frontend
- Unit tests
