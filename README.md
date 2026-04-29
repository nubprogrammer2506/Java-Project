Cab Booking System 🚖
A Java-based desktop application demonstrating Object-Oriented Programming principles with a Swing GUI and MySQL database integration.

📋 Table of Contents

About the Project
Features
Tech Stack
OOP Concepts Demonstrated
Project Structure
Database Schema
Getting Started
How to Run
Screenshots
Future Scope
Author


📖 About the Project
The Cab Booking System is a comprehensive Java desktop application built as part of the Object-Oriented Programming (Core Java) course. It simulates a real-world cab booking platform where users can book rides, select drivers and vehicle types, choose payment methods, and view their booking history — all through an interactive Swing-based GUI backed by a MySQL database.

✨ Features

🚗 Ride Booking — Book a cab by entering name, pickup, and drop location
👨‍✈️ Driver Selection — Choose from Driver A, B, or C with real-time vehicle detail display
⭐ Premium Booking — Optional premium upgrade with ₹100 surcharge (+ ₹50 luxury car option)
💳 Multiple Payment Modes — Cash (no fee) and Card (2% transaction fee)
📜 Booking History — View all past bookings in a sortable table
🚘 Vehicle Info — Display detailed Car and Bike information including base fares
🗄️ Database Persistence — All bookings saved to MySQL in real time
🖥️ Custom Welcome Screen — Gradient UI with institute branding


🛠️ Tech Stack
LayerTechnologyLanguageJava (Core Java)GUI FrameworkJava Swing & AWTDatabaseMySQLDB ConnectivityJDBCIDEEclipse / IntelliJ IDEA / VS CodeBuildManual / javac

🧠 OOP Concepts Demonstrated
1. Inheritance

Vehicle (abstract) → Car, Bike
Booking → PremiumBooking

2. Polymorphism

calculateFare() overridden in PremiumBooking
processPayment() and getTransactionFee() implemented differently in CardPayment vs CashPayment

3. Encapsulation

All class fields are private with public getters/setters

4. Abstraction

Abstract class Vehicle with abstract method getBaseFare()
PaymentMethod interface for polymorphic payment processing


📁 Project Structure
CabBookingSystem/
├── src/
│   ├── WelcomePage.java          # Entry point, splash screen
│   ├── MainFrame.java            # Main booking UI
│   ├── Booking.java              # Base booking class
│   ├── PremiumBooking.java       # Extended booking with surcharge
│   ├── Vehicle.java              # Abstract vehicle class
│   ├── Car.java                  # Car subclass (base fare ₹50)
│   ├── Bike.java                 # Bike subclass (base fare ₹30)
│   ├── PaymentMethod.java        # Payment interface
│   ├── CardPayment.java          # Card payment (2% fee)
│   ├── CashPayment.java          # Cash payment (no fee)
│   └── DatabaseConnection.java   # MySQL connection & CRUD
├── lib/
│   └── mysql-connector-j-x.x.x.jar
└── README.md

🗄️ Database Schema
Database name: cab_booking
sqlCREATE DATABASE cab_booking;

USE cab_booking;

CREATE TABLE bookings (
    id            INT AUTO_INCREMENT PRIMARY KEY,
    name          VARCHAR(100)   NOT NULL,
    pickup        VARCHAR(150)   NOT NULL,
    drop_location VARCHAR(150)   NOT NULL,
    driver        VARCHAR(50)    NOT NULL,
    fare          DECIMAL(10, 2) NOT NULL,
    booking_date  TIMESTAMP      DEFAULT CURRENT_TIMESTAMP
);

⚙️ Getting Started
Prerequisites

Java JDK 8 or above
MySQL Server 5.7 or above
MySQL JDBC Connector JAR (mysql-connector-j)

Installation

Clone the repository

bash   git clone https://github.com/your-username/CabBookingSystem.git
   cd CabBookingSystem

Set up the database

sql   CREATE DATABASE cab_booking;
   USE cab_booking;
   CREATE TABLE bookings (
       id INT AUTO_INCREMENT PRIMARY KEY,
       name VARCHAR(100) NOT NULL,
       pickup VARCHAR(150) NOT NULL,
       drop_location VARCHAR(150) NOT NULL,
       driver VARCHAR(50) NOT NULL,
       fare DECIMAL(10,2) NOT NULL,
       booking_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
   );

Add the JDBC driver
Place mysql-connector-j-x.x.x.jar inside the lib/ folder and add it to your project classpath.
Configure database credentials
In DatabaseConnection.java, update:

java   private static final String URL = "jdbc:mysql://localhost:3306/cab_booking";
   private static final String USER = "your_mysql_username";
   private static final String PASSWORD = "your_mysql_password";

▶️ How to Run

Start your MySQL server on localhost:3306
Ensure the database and table are created (see above)
Compile all Java files:

bash   javac -cp .;lib/mysql-connector-j-x.x.x.jar src/*.java

Run the application:

bash   java -cp .;lib/mysql-connector-j-x.x.x.jar src/WelcomePage

On Linux/macOS, replace ; with : in the classpath


ScreenShots 


<img width="735" height="857" alt="Screenshot 2026-04-29 102004" src="https://github.com/user-attachments/assets/8795cbae-8156-4e4a-abcb-3c3e57ae307c" />
<img width="1910" height="1002" alt="Screenshot 2026-04-29 102039" src="https://github.com/user-attachments/assets/81fd0a4a-e38a-49f7-b26e-f9ccd2259cb4" />
<img width="1919" height="1008" alt="Screenshot 2026-04-29 102044" src="https://github.com/user-attachments/assets/9c0ef70f-02b8-4d23-8201-18ebc87c6f23" />
<img width="859" height="617" alt="Screenshot 2026-04-29 102053" src="https://github.com/user-attachments/assets/f16f8545-b71a-423b-9346-88d7353887b5" />



🔮 Future Scope

 GPS-based distance calculation for accurate fare estimation
 Web or mobile interface for broader accessibility
 User authentication and profile management
 Real-time driver tracking and ride status notifications
 Admin panel for managing drivers, vehicles, and bookings
 Payment gateway integration


👨‍💻 Author
Mayuresh Rekhate
PRN: 202401040187
Department of Computer Engineering
Academic Year: 2025–26
Project Guide: Dr. Vijay Kumar Mantri
