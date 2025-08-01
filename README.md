# Travel Booking System with MySQL

A Java-based bus ticket booking system with MySQL database integration, featuring user authentication, route search, ticket booking, and cancellation.

## 🛠️ Setup Guide

### Prerequisites
- Java JDK 17+
- MySQL Server 8.0+
- MySQL Connector/J 8.0.33

### 🚀 Installation

#### 1. Database Setup
```sql
CREATE DATABASE travel_booking_system;
USE travel_booking_system;

-- Execute all table creation SQLs
CREATE TABLE passengers (
       passenger_id INT PRIMARY KEY AUTO_INCREMENT,
       name VARCHAR(100) NOT NULL,
       age INT NOT NULL,
       gender CHAR(1) NOT NULL,
       email VARCHAR(150) UNIQUE NOT NULL,
       username VARCHAR(50) UNIQUE NOT NULL,
       password VARCHAR(255) NOT NULL,
       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
   );
   ```

   **Drivers Table:**
   ```sql
   CREATE TABLE drivers (
       driver_id INT PRIMARY KEY AUTO_INCREMENT,
       name VARCHAR(100) NOT NULL,
       phone_no VARCHAR(15) NOT NULL,
       email VARCHAR(150) UNIQUE NOT NULL
   );
   ```

   **Bus Details Table:**
   ```sql
   CREATE TABLE bus_details (
       bus_id INT PRIMARY KEY AUTO_INCREMENT,
       total_seats INT NOT NULL,
       register_no VARCHAR(20) UNIQUE NOT NULL,
       seating_type VARCHAR(20) NOT NULL
   );
   ```

   **Bus Schedules Table:**
   ```sql
   CREATE TABLE bus_schedules (
       bus_schedule_id INT PRIMARY KEY AUTO_INCREMENT,
       bus_id INT,
       driver_id INT,
       timing VARCHAR(20) NOT NULL,
       seat_available INT NOT NULL,
       cost DECIMAL(10,2) NOT NULL,
       FOREIGN KEY (bus_id) REFERENCES bus_details(bus_id),
       FOREIGN KEY (driver_id) REFERENCES drivers(driver_id)
   );
   ```

   **Bus Routes Table:**
   ```sql
   CREATE TABLE bus_routes (
       route_id INT PRIMARY KEY AUTO_INCREMENT,
       bus_schedule_id INT,
       start_location VARCHAR(100) NOT NULL,
       end_location VARCHAR(100) NOT NULL,
       duration VARCHAR(20) NOT NULL,
       travel_date DATE NOT NULL,
       FOREIGN KEY (bus_schedule_id) REFERENCES bus_schedules(bus_schedule_id)
   );
   ```

   **Tickets Table:**
   ```sql
   CREATE TABLE tickets (
       ticket_id INT PRIMARY KEY AUTO_INCREMENT,
       passenger_id INT,
       bus_schedule_id INT,
       booking_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
       seat_number INT,
       status ENUM('BOOKED', 'CANCELLED') DEFAULT 'BOOKED',
       FOREIGN KEY (passenger_id) REFERENCES passengers(passenger_id),
       FOREIGN KEY (bus_schedule_id) REFERENCES bus_schedules(bus_schedule_id)
   );
   ```

   **Payments Table:**
   ```sql
   CREATE TABLE payments (
       payment_id INT PRIMARY KEY AUTO_INCREMENT,
       ticket_id INT,
       amount DECIMAL(10,2) NOT NULL,
       payment_status ENUM('PAID', 'PENDING', 'CANCELLED') DEFAULT 'PENDING',
       payment_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
       FOREIGN KEY (ticket_id) REFERENCES tickets(ticket_id)
   );
-- Insert sample data using INSERT statements
2. Configure Database Connection
Edit DatabaseConnection.java:
private static final String URL = "jdbc:mysql://localhost:3306/travel_booking_system";
private static final String USERNAME = "root"; 
private static final String PASSWORD = "your_mysql_password";
3. Project Structure

travel-booking-system/
├── .vscode/(optional)
│   └── settings.json
├── src/
│   ├── DatabaseConnection.java
│   ├── Passenger.java
│   ├── PassengerDAO.java
│   ├── BusRouteInfo.java
│   ├── BusRouteDAO.java
│   ├── TicketInfo.java
│   ├── TicketDAO.java
│   ├── PaymentInfo.java
│   ├── PaymentDAO.java
│   ├── TravelBookingSystemDB.java (Main class)
│   └── *.class files (after compilation)
├── lib/
│   └── mysql-connector-java-8.0.33.jar
└── bin/ (optional - for organized output)

4. Add Dependencies
Place mysql-connector-java-8.0.33.jar in the lib/ folder

🖥️ Compilation & Execution

# Compile (from src/ directory)
javac -cp ".:../lib/mysql-connector-java-8.0.33.jar" *.java

# Run (from project root)
java -cp "src:lib/mysql-connector-java-8.0.33.jar" TravelBookingSystemDB

🔍 Testing
Register a new user

Search routes (e.g., Mumbai → Pune)

Book tickets

View/Cancel bookings
