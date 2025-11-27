# Hotel Booking System

This is a simple Java desktop application built with a Swing GUI, designed to manage hotel room bookings efficiently. It uses **MySQL** as the backend database to store all booking data.

---

## Features

* **Add New Bookings**: Easily create new bookings, capturing essential details such as customer name, chosen room type, and specific check-in and check-out dates.
* **Input Validation**: Includes robust **input validation** and **error handling** directly within the graphical user interface to ensure data integrity and a smooth user experience.
* **Database Operations**: Supports comprehensive **CRUD operations** (Create, Read, Update, Delete) on booking data through well-structured Data Access Object (DAO) methods.

---

## Technologies Used

* **Java SE**: The core platform for the application logic, utilizing **Swing** for its graphical user interface components.
* **MySQL**: The robust relational database management system chosen for storing all booking-related information.
* **JDBC (Java Database Connectivity)**: The standard Java API used for connecting to and interacting with the MySQL database.
* **MySQL Connector/J**: The specific JDBC driver that enables seamless communication between your Java application and the MySQL server.

---

## Setup Instructions

Follow these steps to get the Hotel Booking System up and running on your local machine:

1.  **Clone the Repository**:
    ```bash
    git clone <your-repo-url>
    cd HotelBookingSystem
    ```

2.  **MySQL Installation**: Make sure **MySQL is installed and running** on your system.

3.  **Create Database and Table**: Execute the following SQL commands in your MySQL client (e.g., MySQL Workbench, command-line client) to set up the required database and table:
    ```sql
    CREATE DATABASE hotel_booking;
    USE hotel_booking;

    CREATE TABLE bookings (
        id INT AUTO_INCREMENT PRIMARY KEY,
        name VARCHAR(100) NOT NULL,
        room_type VARCHAR(50) NOT NULL,
        check_in DATE NOT NULL,
        check_out DATE NOT NULL
    );
    ```

4.  **Update Database Credentials**: Open the `dao/BookingDAO.java` file and update the database connection details to match your MySQL setup:
    ```java
    private final String URL = "jdbc:mysql://localhost:3306/hotel_booking?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private final String USER = "root";
    private final String PASS = "your_mysql_password"; // <-- IMPORTANT: Replace 'your_mysql_password' with your actual MySQL root password
    ```

5.  **Compile the Project**: Navigate to the `HotelBookingSystem` directory in your terminal and compile the Java source files. Ensure you have the MySQL Connector/J JAR in the `lib` folder.
    ```bash
    javac -d bin -cp "lib/mysql-connector-j-9.3.0.jar" dao/*.java model/*.java ui/*.java Main.java
    ```

6.  **Run the Application**: After successful compilation, you can run the application from your terminal:
    ```bash
    java -cp "bin;lib/mysql-connector-j-9.3.0.jar" Main
    ```

---

## Usage

Once the application launches, you'll see a simple GUI form. Fill in the required booking details and click the **"Book Now"** button. The application will provide feedback through pop-up messages, indicating whether the booking was successful or if any errors occurred.

---

## Future Improvements

We have plans to enhance the system with the following features:

* **Booking List View**: Implement a dedicated section to display all existing bookings in a clear, sortable, and searchable list.
* **GUI Update/Delete Options**: Integrate direct options within the GUI to allow users to update or delete existing bookings easily.
* **User Authentication**: Add a secure user authentication system to control access to the application.
* **Improved UI/UX**: Enhance the overall user interface and user experience for a more intuitive and visually appealing application.

---

## Team

This project was developed by **Code Crafters**.

* **Team Leader**: Aryan Srivastava
* **Team Members**:
    * Shubham Kumar Pandey (Shubham.24scse1010042@galgotiasuniversity.ac.in)
    * Aryan Srivastava (Aryan.24SCSE1010496@galgotiasuniversity.ac.in)
    * Devansh Kumar Gupta (devansh.24scse1011343@galgotiasuniversity.ac.in)
    * Kartik Tomar (Kartik.24scse1010278@galgotiasuniversity.ac.in)
