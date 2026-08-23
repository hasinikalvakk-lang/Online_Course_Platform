# 🎓 Online Course Platform

A **console-based Online Course Platform developed in Java with MySQL database integration**. This project demonstrates core **Object-Oriented Programming (OOP)** concepts along with **JDBC database connectivity** and CRUD operations.

The platform provides separate functionalities for **Students and Instructors**, allowing users to log in, view courses, enroll in courses, make payments, track progress, and manage courses.

---

## 📌 Project Overview

The Online Course Platform simulates a basic Learning Management System (LMS) through a command-line interface.

The application includes:

- Student and Instructor login
- User profile viewing
- Course viewing and management
- Student course enrollment
- Payment processing simulation
- Student progress tracking
- Course creation, updating, and deletion
- Input validation and custom exception handling
- MySQL database integration using JDBC
- Persistent storage of users, courses, and enrollments

The project was designed to demonstrate how **Java OOP concepts and database connectivity** can be combined to build a practical application.

---

# ✨ Features

## 👨‍🎓 Student

After logging in, a student can:

1. View Profile
2. View Available Courses
3. Enroll in a Course
4. Make a Payment
5. View Learning Progress
6. View Enrolled Courses
7. Logout

---

## 👨‍🏫 Instructor

After logging in, an instructor can:

1. View Profile
2. Create a Course
3. View Courses
4. Update a Course
5. Delete a Course
6. Logout

---

# 📚 Course Management

The platform supports complete course management operations.

### Operations

- Add new courses
- View available courses
- Update course details
- Delete courses
- Fetch courses using Course ID
- Validate course names
- Validate course prices
- Store course information in MySQL

The project implements CRUD operations using JDBC:

| Operation | Description |
|---|---|
| Create | Add a new course |
| Read | View or fetch courses |
| Update | Modify course details |
| Delete | Remove a course |

---

# 🗄️ Database Integration

The application is connected to a **MySQL database using JDBC**.

The database provides persistent storage for:

- Users
- Students
- Instructors
- Courses
- Enrollments

### Database Tables

#### 👤 Users

Stores user information such as:

- User ID
- Name
- Age
- Password
- Role
- Specialization
- Address details

#### 📚 Courses

Stores:

- Course ID
- Course Name
- Price
- Instructor ID

#### 📝 Enrollments

Stores:

- Enrollment ID
- Student ID
- Course ID
- Learning Progress

---

# 🔗 JDBC Connectivity

The project uses **MySQL Connector/J** to connect the Java application with the MySQL database.

### Database Connection Flow

Java Application
       │
       ▼
 DBConnection.java
       │
       ▼
 JDBC Driver
       │
       ▼
 MySQL Server
       │
       ▼
Online Course Platform Database

The DBConnection.java class is responsible for establishing the connection between Java and MySQL.

Example connection details:

Connection con = DBConnection.getConnection();

The application uses:

Connection

PreparedStatement

ResultSet

SQLException

to perform database operations.

🧩 OOP Concepts Demonstrated

This project focuses on applying Java OOP concepts in a practical application.

| Concept                       | Implementation                                 |
| ----------------------------- | ---------------------------------------------- |
| **Encapsulation**             | Private fields with getters and setters        |
| **Inheritance**               | `Student` and `Instructor` extend `User`       |
| **Abstraction**               | Abstract `Person` and `User` classes           |
| **Polymorphism**              | Method overriding and interface implementation |
| **Method Overloading**        | Multiple `insert()` methods in `CourseManager` |
| **Method Overriding**         | `getRole()` and `getDetails()` implementations |
| **Interface**                 | `CourseOperations` and `PaymentGateway`        |
| **Default Interface Methods** | `log()` and `paymentMessage()`                 |
| **Composition**               | `Student` has an `Address`                     |
| **Inner Class**               | `Student.Progress`                             |
| **Static Block**              | Static initialization in `Person`              |
| **Copy Constructor**          | Copy constructor in `Student`                  |
| **Custom Exception**          | `InvalidCourseException`                       |
| **equals() Overriding**       | Student comparison using User ID               |
| **JDBC**                      | Java-MySQL database connectivity               |
| **CRUD Operations**           | Create, Read, Update and Delete using MySQL    |


For example, Student and Instructor inherit common information from User, while providing their own implementations for roles and details.

🏗️ Project Structure
OnlineCoursePlatform/
│
├── src/
│   │
│   ├── Address.java
│   ├── Course.java
│   ├── CourseManager.java
│   ├── CourseOperations.java
│   ├── DBConnection.java
│   ├── EnrollmentManager.java
│   ├── Instructor.java
│   ├── InvalidCourseException.java
│   ├── MainApp.java
│   ├── PaymentGateway.java
│   ├── Person.java
│   ├── Student.java
│   ├── User.java
│   └── UserManager.java
│
├── mysql-connector-j-8.x.x.jar
│
└── README.md
---
📂 Important Classes
MainApp.java

Contains the main application flow.

Responsibilities include:

Main menu

Student login

Instructor login

Student menu

Instructor menu

Course operations

Enrollment

Payment simulation

DBConnection.java

Responsible for connecting the Java application to MySQL.

It provides a reusable database connection for the application.

Course.java

Represents a course.

Contains:

Course ID

Course Name

Price

Instructor

CourseManager.java

Handles course-related operations.

Functions include:

Insert course

Update course

Delete course

Fetch course

Display courses

Count courses

Course data is managed using MySQL database operations.

UserManager.java

Handles user-related database operations.

Functions may include:

Fetching users

Student login

Instructor login

Retrieving user information

EnrollmentManager.java

Handles student course enrollment.

Responsibilities include:

Enrolling students

Storing enrollment information

Viewing enrolled courses

Managing learning progress

User.java

Provides common user information and functionality.

Common properties include:

Name

Age

User ID

Password

Student.java

Represents a student.

Features include:

Course information

Address

Learning progress

Copy constructor

equals() overriding

Instructor.java

Represents an instructor.

Contains:

Instructor details

Specialization

Course management functionality

Address.java

Represents a student's address.

This demonstrates composition, where a Student HAS-A Address.

CourseOperations.java

Defines course management operations using an interface.

Methods include:

insert()

update()

delete()

fetch()

PaymentGateway.java

Defines payment functionality.

Payment processing is currently simulated.

InvalidCourseException.java

Custom exception used to validate invalid course data.

Examples:

Course cannot be null

Course name cannot be empty

Course price cannot be negative

🔄 Application Flow
                    ┌──────────────────────┐
                    │       MainApp        │
                    └──────────┬───────────┘
                               │
                         Main Menu
                               │
              ┌────────────────┼────────────────┐
              │                │                │
              ▼                ▼                ▼
       Student Login    Instructor Login   View Courses
              │                │
              ▼                ▼
        Student Menu      Instructor Menu
              │                │
       ┌──────┼──────┐    ┌────┼───────────┐
       │      │      │    │    │           │
     View   Enroll  Pay  Create Update    Delete
    Profile Course Course Course Course   Course
       │
       ▼
  View Progress
       │
       ▼
     MySQL Database
💻 Technologies Used
| Technology        | Purpose                   |
| ----------------- | ------------------------- |
| Java              | Main programming language |
| MySQL             | Database                  |
| JDBC              | Database connectivity     |
| MySQL Connector/J | JDBC Driver               |
| Eclipse IDE       | Development environment   |
| Java Collections  | Data handling             |
| Scanner           | User input                |
| OOP               | Application design        |
| Git               | Version control           |
| GitHub            | Project collaboration     |

▶️ How to Run
1. Clone the Repository
git clone https://github.com/hasinikalvakk-lang/Online_Course_Platform.git
2. Open the Project

Open the project in:

Eclipse IDE

IntelliJ IDEA

VS Code
3. Create the MySQL Database

Open MySQL Workbench and create the required database.

Example:

CREATE DATABASE online_course_platform;

Then select the database:

USE online_course_platform;

Create the required tables:

users

courses

enrollments

4. Add MySQL Connector/J

Download and add the MySQL Connector/J .jar file to the project build path.

In Eclipse:

Right Click Project
        ↓
Build Path
        ↓
Configure Build Path
        ↓
Libraries
        ↓
Add External JARs
        ↓
Select mysql-connector-j.jar
5. Configure Database Connection

Open:

DBConnection.java

Configure your MySQL credentials.

Example:

private static final String URL =
        "jdbc:mysql://localhost:3306/online_course_platform";

private static final String USER = "root";

private static final String PASSWORD = "your_password";

Replace:

your_password

with your MySQL password.

6. Run the Application

Run:

MainApp.java

The console will display the main menu.

🔐 Sample Login Credentials

The database contains sample users for demonstration.

👨‍🎓 Student

User ID: S101

Password: 1234

👨‍🏫 Instructor

User ID: I101

Password: 1234

Login credentials depend on the data available in the MySQL database.

📸 Application Screenshots
Main Menu
<img width="604" height="387" alt="Main Menu" src="https://github.com/user-attachments/assets/423eb2b7-e102-4a9f-a3e4-c02e8f82ed14" />
Student Login
<img width="853" height="514" alt="Student Login" src="https://github.com/user-attachments/assets/67c6d4da-07fc-4b54-8d20-382206d30e71" />
Student Menu
<img width="1016" height="694" alt="Student Menu" src="https://github.com/user-attachments/assets/ce58f585-e10f-40ea-87da-a6f2ca78453e" />
Course Listing
<img width="673" height="726" alt="Course Listing" src="https://github.com/user-attachments/assets/a950dd70-8ccf-46cd-af8d-028fd7c4fa6e" />
Instructor Menu
<img width="601" height="432" alt="Instructor Menu" src="https://github.com/user-attachments/assets/f6613131-4c63-4297-a342-073a3cef1d25" />
Payment
<img width="700" height="741" alt="Payment" src="https://github.com/user-attachments/assets/29978428-af8f-41dd-a4b1-dee6d6a9b476" />
📚 Example Courses

The platform contains example courses such as:

Course	Price
Java Programming	₹500

Python Programming	₹600

Web Development	₹800

Database Management	₹700

Data Structures	₹900

Course information is stored and retrieved from the MySQL database.

📝 Course Enrollment

Students can enroll in available courses.

The enrollment process stores information in the database:

Student
   │
   ▼
Select Course
   │
   ▼
EnrollmentManager
   │
   ▼
Enrollments Table
   │
   ▼
Enrollment Successful

Each enrollment can store:

Enrollment ID

Student ID

Course ID

Learning Progress

💳 Payment

The payment functionality is currently implemented as a simulation.

When a student selects a course for payment:

The course is selected

Course price is displayed

Payment success message is shown

Example:

Course: Java Programming

Amount: ₹500

Payment processed successfully!

No real payment gateway is currently integrated.

🗄️ Database Operations

The project performs database operations using JDBC.

Insert Course

Java Application
      ↓
PreparedStatement
      ↓
INSERT INTO courses
      ↓
MySQL Database

Fetch Course

Java Application
      ↓
SELECT Query
      ↓
ResultSet
      ↓
Course Object

Update Course

Java Application
      ↓
UPDATE courses
      ↓
MySQL Database

Delete Course

Java Application
      ↓
DELETE FROM courses
      ↓
MySQL Database

🔒 Exception Handling

The project handles exceptions such as:

Invalid course information

Database connection errors

SQL exceptions

Invalid user input

Custom exception:

InvalidCourseException

Example validation:

Course name cannot be empty.

Course price cannot be negative.

Course cannot be null.
⚠️ Current Limitations

This is an educational console-based project and currently has some limitations:

No graphical user interface

Basic authentication

Passwords are not encrypted

Payment gateway is simulated

No real online payment integration

Limited validation

No administrator module

Database credentials may need manual configuration

🚀 Future Enhancements

Possible improvements include:

Develop a GUI using JavaFX

Develop a web-based frontend

Implement secure password hashing

Add administrator functionality

Add search and filtering

Add instructor-specific course ownership

Implement real payment gateway integration

Add advanced course progress tracking

Add email notifications

Add course certificates

Create REST APIs using Spring Boot

Deploy the application to the cloud

🎯 Learning Objectives

This project demonstrates how different Java concepts can work together in a practical application.

The main learning objectives include:

Understanding Object-Oriented Programming

Applying inheritance and abstraction

Implementing interfaces and polymorphism

Using method overloading and overriding

Working with composition

Implementing custom exceptions

Performing CRUD operations

Connecting Java applications with MySQL

Using JDBC

Working with PreparedStatement

Working with ResultSet

Building menu-driven applications

Using Git and GitHub for collaboration

👩‍💻 Team Members
Manognya Donthi

Kalva Hasini

Archana Bhashaveni

Chintala Hasini

Andhe SindhuPriya

Chundu Mrudula

Gundelli Varshitha

E SaiRakshitha

B.Tech – Computer Science Engineering

🤝 Collaboration


This project is developed as a collaborative academic project using:

Git
GitHub
Shared repository contributions

Each team member can contribute features, improvements, and database integration through commits and pull requests.

⭐ Conclusion

The Online Course Platform demonstrates the integration of Java OOP concepts with MySQL database connectivity in a practical console-based application.

The project combines:

Java OOP
     +
JDBC
     +
MySQL
     +
CRUD Operations
     +
Git & GitHub
     =
Online Course Platform

This project provides a strong foundation for understanding how object-oriented applications can interact with databases and can be extended into a complete Learning Management System in the future.

⭐ If you found this project useful, consider giving the repository a star!
