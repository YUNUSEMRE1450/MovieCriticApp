

# MovieCritics App

MovieCritics is a role-based desktop application that aims to provide a safe movie tracking and reviewing environment for families. Developed in accordance with system analysis and design processes, the project features a completely separated structure for parents and children.

## System Analysis and Modeling

Prior to the development process, a detailed system requirements analysis was conducted. User interactions and data processing pipelines were modeled using Level 1 Data Flow Diagrams (DFD Level 1) and detailed Use Case scenarios.

## Features

* **Role-Based Access and Security:** Secure redirection to Parent or Child interfaces based on the logged-in user's role in the database.
* **Parent Panel:**
* Adding new movies to the system, and deleting or editing existing ones (CRUD operations).
* Managing child user accounts, including setting passwords and authorizations.
* Viewing analytics and statistics related to movie data and user interactions.


* **Child Panel:**
* Searching for age-appropriate content and viewing details.
* Rating watched movies (from 1 to 10) and leaving comments.
* Creating and managing a personal watchlist for movies they want to see.


* **Advanced Data Validation:** Checking for empty fields during form submissions, catching incorrect data types (Type mismatch), and preventing logical boundary violations (e.g., entering a score greater than 10).

## Technologies Used

* **Programming Language:** Java
* **User Interface (GUI):** Java Swing (Nimbus Look and Feel)
* **Database:** MySQL
* **Database Driver:** JDBC (`com.mysql.cj.jdbc.Driver`)

## Setup and Execution

1. Ensure that the MySQL server is installed and running on your computer.
2. Create a database named `MovieCriticsDB` in MySQL and import the required tables for the application.
3. Open the `DBConnection.java` file in your IDE and update the connection details according to your local database settings:

private static final String URL = "jdbc:mysql://localhost:3306/MovieCriticsDB";
private static final String USER = "root"; // Your MySQL username
private static final String PASSWORD = "your_password"; // Your MySQL password




4. Add the `mysql-connector-j` (.jar) library to the project's dependencies to establish the database connection.
5. Run the `MovieCriticApp.java` main class to start the application (this will directly open the login screen).
