# 🎓 Student Performance Management System

A desktop-based Student Performance Management System developed using **Java**, **JavaFX**, **JDBC**, and **MySQL**. The application provides secure login functionality for both students and lecturers, allowing users to access academic performance information based on their roles.

---

## 📌 Features

- Student Login Authentication
- Lecturer Login Authentication
- Role-based Access Control
- View Student Performance Report
- Subject-wise Marks Display
- Automatic Total and Percentage Calculation
- Pass/Fail Result Generation
- MySQL Database Integration using JDBC
- Secure Database Queries using PreparedStatement

---

## 🛠️ Technologies Used

- Java
- JavaFX
- JDBC
- MySQL
- SQL

---

## 📂 Project Structure

```
Student-Performance-Management-System/
│
├── StudentPerformance.java
└── README.md
```

---

## 🗄️ Database Tables

The application uses the following database tables:

- studentlogin
- lecturerlogin
- studentlist1

---

## 🚀 How to Run

### 1. Create the MySQL database

```sql
CREATE DATABASE db;
USE db;
```

### 2. Create the required tables

Create the following tables:

- studentlogin
- lecturerlogin
- studentlist1

### 3. Update database credentials

Modify the following values inside `StudentPerformance.java`:

```java
private static final String DB_URL = "jdbc:mysql://localhost:3307/db";
private static final String USER = "root";
private static final String PASSWORD = "your_password";
```

### 4. Compile

```bash
javac --module-path "<JavaFX SDK>/lib" --add-modules javafx.controls,javafx.graphics -cp ".;<mysql-connector-jar>" StudentPerformance.java
```

### 5. Run

```bash
java --module-path "<JavaFX SDK>/lib" --add-modules javafx.controls,javafx.graphics -cp ".;<mysql-connector-jar>" StudentPerformance
```

---

## 📷 Application Workflow

1. Login as Student or Lecturer
2. Student can view only their own performance
3. Lecturer can search any student using the roll number
4. View marks, total, percentage, and pass/fail status

---

## 🎯 Learning Outcomes

This project helped me gain practical experience with:

- Core Java Programming
- JavaFX GUI Development
- JDBC Database Connectivity
- SQL Queries
- PreparedStatement
- Event Handling
- Exception Handling
- Role-based Authentication

---

## 👨‍💻 Author

**Naga Lakshmi Velagala**

GitHub: https://github.com/Navya102006
