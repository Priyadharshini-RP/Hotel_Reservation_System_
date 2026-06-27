# Hotel_Reservation_System_

A console-based **Hotel Reservation System** developed in **Java** that simulates a real-world hotel booking process. The application allows users to search available rooms, book and cancel reservations, view booking details, and manage customer reservations. Booking information is stored using **File I/O**, ensuring room availability is maintained even after restarting the application.

## Features

* Customer Login
* View Available Rooms
* Search Rooms by Category (Standard, Deluxe, Suite)
* Book Rooms with Payment Simulation
* Cancel Existing Reservations
* View Booking Details
* Automatic Room Availability Management
* File-Based Storage for Booking Records
* Menu-Driven Console Interface

## Technologies Used

* Java
* Object-Oriented Programming (OOP)
* Collections Framework (`ArrayList`, `HashMap`)
* File I/O (`File`, `FileWriter`, `Scanner`)
* Exception Handling

## OOP Concepts Implemented

* Classes and Objects
* Encapsulation
* Constructors
* Method Decomposition
* Collections (`ArrayList`, `HashMap`)
* File Handling for Data Persistence

## Project Structure

* **Room** – Stores room number, category, price, and booking status.
* **Reservation** – Stores reservation details including room number, room type, number of days, and total bill.
* **Customer** – Manages customer information and reservation history.
* **HotelSystem** – Handles room management, booking, cancellation, payment simulation, file storage, and customer operations.
* **HotelApp** – Main class used to start the application.

## Room Categories

* **Standard** – Rs1000 per day
* **Deluxe** – Rs2000 per day
* **Suite** – Rs4000 per day

## How to Run

1. Compile the program:

   ```
   javac HotelApp.java
   ```
2. Run the application:

   ```
   java HotelApp
   ```

## Future Enhancements

* User Registration and Password Authentication
* Online Payment Gateway Integration
* Check-in and Check-out Management
* Booking Modification Feature
* Database Integration (MySQL)
* Admin Dashboard for Room Management
* Graphical User Interface (GUI) using Java Swing or JavaFX

This project was developed as a beginner-friendly Java application to demonstrate Object-Oriented Programming concepts, file handling, and a simple hotel reservation workflow through a console-based interface.
