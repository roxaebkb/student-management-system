# Student Management System

## Overview

Student Management System is a desktop application developed in Java using Swing for the graphical user interface and MySQL as the database management system. The application demonstrates the implementation of Object-Oriented Programming (OOP) concepts together with database connectivity through JDBC.

The system allows users to manage student records by performing Create, Read, Update, and Delete (CRUD) operations.

---

## Features

### Create Student

* Add a new student to the database.
* Store student name and email address.

### Search Student

* Retrieve a student record using the student ID.

### Update Student

* Modify an existing student's information.

### Delete Student

* Remove a student record from the database.

### Display All Students

* View all students in a table format.

### User-Friendly Interface

* Built using Java Swing components.
* Simple and intuitive design.

---

## Technologies Used

* Java
* Java Swing
* JDBC (Java Database Connectivity)
* MySQL
* Git & GitHub

---

## Project Structure

```text
JavaDatabaseApp/
│
├── lib/
│   └── mysql-connector-j-9.7.0.jar
│
├── src/
│   ├── Student.java
│   ├── DatabaseConnection.java
│   ├── StudentDAO.java
│   └── StudentApp.java
│
└── README.md
```

---

## Database Configuration

Create the database:

```sql
CREATE DATABASE student_db;
```

Use the database:

```sql
USE student_db;
```

Create the students table:

```sql
CREATE TABLE students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL
);
```

---

## Application Architecture

```text
+-------------------+
|   StudentApp      |
|      (GUI)        |
+---------+---------+
          |
          v
+-------------------+
|    StudentDAO     |
| Database Actions  |
+---------+---------+
          |
          v
+-------------------+
| DatabaseConnection|
|   JDBC Connection |
+---------+---------+
          |
          v
+-------------------+
|      MySQL        |
|     Database      |
+-------------------+
```

---

## How to Compile

```bash
javac -cp "lib/*:src" src/*.java
```

---

## How to Run

```bash
java -cp "lib/*:src" StudentApp
```

---

## OOP Concepts Demonstrated

This project demonstrates:

* Classes and Objects
* Encapsulation
* Constructors
* Getters and Setters
* Separation of Concerns
* Data Access Object (DAO) Pattern
* Database Connectivity using JDBC

---

## Future Improvements

* Student registration numbers
* Course management
* Login and authentication
* Search by name or email
* Input validation
* Report generation
* Export to PDF or Excel

---

## Author

**Bienvenu Ushindi**

Bachelor of Information Technology

Object-Oriented Programming II (OOP2) Project
