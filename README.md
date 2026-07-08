# Hotel Reservation System 🏨

A robust, console-based **Hotel Reservation System** built using **Java** and **MySQL**. This project demonstrates the practical implementation of core Object-Oriented Programming (OOP) concepts alongside **Java Database Connectivity (JDBC)** to manage backend operations such as guest reservations, room tracking, and real-time database updates.

Designed primarily from the perspective of hotel reception management, this application automates daily workflows seamlessly through an interactive command-line interface.

---

## 🚀 Features

The system offers a comprehensive menu to handle five core operations:
1. **Book a Room:** Register a new guest reservation, assign room numbers, and capture contact details.
2. **View Reservations:** Fetch and display all active guest bookings directly from the MySQL database in a structured layout.
3. **Get Room Number:** Quickly look up a specific guest's allocated room number using their name or booking details.
4. **Update Reservation:** Modify existing booking details dynamically (e.g., reassigning a room after a checkout).
5. **Delete Reservation:** Cancel bookings and free up room slots instantly.
6. **Exit System:** Safe termination of database connections featuring a custom, smooth multi-threaded loading/exiting animation.

---

## 🛠️ Tech Stack & Concepts Used

- **Language:** Java (JDK 8 or above)
- **Database:** MySQL
- **Connectivity:** JDBC (Java Database Connectivity) API (`java.sql.*`)
- **IDE Support:** IntelliJ IDEA / Eclipse
- **Core OOP Principles Applied:**
  - **Encapsulation:** Protecting data mapping models.
  - **Abstraction:** Using JDBC interfaces like `Connection`, `Statement`, and `ResultSet` to execute queries without exposing internal driver implementations.
- **Advanced Java:** Multi-threading (`Thread.sleep()`) utilized to simulate background processing and dynamic console text animations.

---

## 🗄️ Database Structure

Before running the application, make sure you have a MySQL instance running. Create a database named `hotel_db` (or your preferred name) and execute the following SQL script to set up the reservations table:

```sql
CREATE DATABASE IF NOT EXISTS hotel_management;
USE hotel_management;

CREATE TABLE reservations (
    booking_id INT AUTO_INCREMENT PRIMARY KEY,
    guest_name VARCHAR(100) NOT NULL,
    room_number INT NOT NULL,
    contact_number VARCHAR(15) NOT NULL,
    reservation_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
