# 🚌 Bus Reservation System

A **Bus Reservation System** developed using **Java Swing, JDBC, and MySQL**. The application provides a simple graphical interface for managing bus details, passenger bookings, seat availability, and reservation records.

## 📌 Project Overview

The Bus Reservation System is a desktop-based Java application designed to simplify the process of reserving bus seats and managing passenger information.

The system allows users to:

* View available buses
* Check seat availability
* Book bus tickets
* Store passenger details
* Validate booking dates
* Manage booking records
* Store and retrieve data from a MySQL database

The project demonstrates **Object-Oriented Programming (OOP), Java Swing GUI development, JDBC database connectivity, and CRUD operations**.

## 🛠️ Technologies Used

* **Java**
* **Java Swing** – Graphical User Interface
* **JDBC** – Java Database Connectivity
* **MySQL** – Database
* **IntelliJ IDEA** – Development Environment
* **MySQL Workbench** – Database Management

## ✨ Features

### 👤 Passenger Management

* Enter passenger information
* Store passenger details in the database
* Retrieve booking information

### 🚌 Bus Management

* Maintain bus details
* View available buses
* Check available seats

### 🎫 Seat Reservation

* Select a bus
* Enter journey/booking details
* Reserve available seats
* Prevent booking of unavailable seats

### 📅 Date Validation

* Validate booking/journey dates
* Maintain date-specific booking records

### 🗄️ Database Management

* MySQL database integration using JDBC
* Insert, retrieve, update, and delete records
* Store bus and reservation information persistently

## 🏗️ Project Structure

```text
Bus-Reservation-System/
│
├── src/
│   ├── Bus.java
│   ├── Booking.java
│   ├── Main.java
│   └── ...
│
├── database/
│   └── bus_reservation.sql
│
├── screenshots/
│   └── ...
│
├── README.md
└── .gitignore
```

## 🔄 Application Workflow

```text
Start Application
       ↓
   Login / Main Menu
       ↓
   Select Bus
       ↓
Check Seat Availability
       ↓
Enter Passenger Details
       ↓
Validate Booking Details
       ↓
   Reserve Seat
       ↓
Store Booking in MySQL
       ↓
Display Booking Details
```

## 🗃️ Database

The application uses **MySQL** to store bus and reservation information.

Example database entities include:

### Bus

| Field           | Description       |
| --------------- | ----------------- |
| bus_id          | Unique bus ID     |
| bus_number      | Bus number        |
| source          | Starting location |
| destination     | Destination       |
| total_seats     | Total seats       |
| available_seats | Available seats   |

### Booking

| Field          | Description                   |
| -------------- | ----------------------------- |
| booking_id     | Unique booking ID             |
| passenger_name | Passenger name                |
| bus_id         | Selected bus                  |
| booking_date   | Date of booking               |
| seat_number    | Reserved seat                 |
| contact        | Passenger contact information |

## 🔌 JDBC Connectivity

The project uses **JDBC** to connect Java with MySQL.

The basic database workflow is:

```text
Java Application
       ↓
     JDBC
       ↓
     MySQL
       ↓
Database Tables
```

JDBC is used to execute SQL queries and perform database operations such as:

* `INSERT`
* `SELECT`
* `UPDATE`
* `DELETE`

## ▶️ How to Run

### 1. Clone the Repository

```bash
git clone https://github.com/your-username/Bus-Reservation-System.git
```

### 2. Open the Project

Open the project in **IntelliJ IDEA** or another Java IDE.

### 3. Configure MySQL

Create a MySQL database:

```sql
CREATE DATABASE bus_reservation;
```

Then create the required tables using the SQL script provided in the `database` folder.

### 4. Configure Database Connection

Update the JDBC connection details in the Java database connection class:

```java
String url = "jdbc:mysql://localhost:3306/bus_reservation";
String username = "root";
String password = "your_password";
```

Replace `your_password` with your MySQL password.

### 5. Add MySQL JDBC Driver

Make sure the **MySQL Connector/J** dependency is added to the project.

### 6. Run the Application

Run:

```text
Main.java
```

The Java Swing interface will launch.

## 💡 OOP Concepts Used

This project demonstrates several important Java concepts:

* **Classes and Objects**
* **Encapsulation**
* **Constructors**
* **Methods**
* **Inheritance** (where applicable)
* **Exception Handling**
* **Collections**
* **Database Connectivity**

For example, separate classes can be used for entities such as:

```text
Bus
Booking
Passenger
DatabaseConnection
Main
```

## 🧪 CRUD Operations

The system demonstrates CRUD operations:

| Operation | Purpose                        |
| --------- | ------------------------------ |
| Create    | Add new bus/booking records    |
| Read      | View buses and booking details |
| Update    | Modify existing records        |
| Delete    | Remove records                 |

## 🔐 Input Validation

The application validates important user inputs such as:

* Passenger details
* Bus selection
* Seat availability
* Booking date
* Required fields

This helps prevent invalid or incomplete bookings.

## 📸 Screenshots

Add screenshots of your application here:

```text
screenshots/
├── main-menu.png
├── bus-selection.png
├── booking-form.png
├── seat-availability.png
└── database.png
```

Example:

```markdown
![Main Menu](screenshots/main-menu.png)
```

## 🎯 Learning Outcomes

Through this project, I gained practical experience in:

* Java programming
* Object-Oriented Programming
* Java Swing GUI development
* MySQL database design
* JDBC connectivity
* SQL queries
* CRUD operations
* Input validation
* Desktop application development

## 🚀 Future Enhancements

Possible future improvements include:

* User authentication and login
* Online payment integration
* Ticket cancellation
* PDF ticket generation
* Email/SMS booking confirmation
* Admin dashboard
* REST API integration
* Improved seat-selection interface

## 👩‍💻 Author

**Yogyata Shukla**

B.Tech – Computer Science & Artificial Intelligence

---

⭐ If you find this project useful, consider giving the repository a star!
