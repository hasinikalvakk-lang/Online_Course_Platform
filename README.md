# 🎓 Online Course Platform

A **console-based Online Course Platform developed in Java** to demonstrate core Object-Oriented Programming (OOP) concepts through a simple course management system.

The project provides separate menus for **Students and Instructors**, allowing users to log in, view courses, enroll in courses, make payments, track progress, and manage courses.

## 📌 Project Overview

The Online Course Platform simulates a basic learning management system through a command-line interface.

The application includes:

* Student and Instructor login
* Course viewing and management
* Student course enrollment
* Payment processing simulation
* Student progress tracking
* Course creation, updating, and deletion
* Profile information display
* Input validation and custom exception handling

The project was designed primarily to practice and demonstrate **Java OOP concepts** in a practical application.

## ✨ Features

### 👨‍🎓 Student

After logging in, a student can:

1. View profile
2. View available courses
3. Enroll in a course
4. Make a payment
5. View learning progress
6. Logout

### 👨‍🏫 Instructor

After logging in, an instructor can:

1. View profile
2. Create a course
3. View courses
4. Update a course
5. Delete a course
6. Logout

### 📚 Course Management

The platform supports:

* Adding courses
* Viewing courses
* Updating course details
* Deleting courses
* Fetching courses using Course ID
* Course price validation
* Course name validation

The application starts with sample courses including **Java Programming, Python Programming, Web Development, Database Management, and Data Structures**.

## 🧩 OOP Concepts Demonstrated

This project focuses on applying Java OOP concepts in a practical way.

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

For example, `Student` and `Instructor` inherit common user information from `User`, while providing their own role and details implementations.

## 🏗️ Project Structure

```text
OnlineCoursePlatform/
│
├── Address.java
├── Course.java
├── CourseManager.java
├── CourseOperations.java
├── Instructor.java
├── InvalidCourseException.java
├── MainApp.java
├── PaymentGateway.java
├── Person.java
├── Student.java
└── User.java
```

### Important Classes

**`MainApp.java`**
Contains the main application flow, login system, menus, enrollment, payment, and course operations.

**`Course.java`**
Represents a course with its ID, name, price, and instructor.

**`CourseManager.java`**
Handles course insertion, updating, deletion, fetching, and displaying courses.

**`User.java`**
Provides common user information and login functionality.

**`Student.java`**
Represents students and includes course information, address, and progress tracking.

**`Instructor.java`**
Represents instructors and their specialization.

**`CourseOperations.java`**
Defines course management operations through an interface.

**`PaymentGateway.java`**
Defines the payment operation and a default payment message.

**`InvalidCourseException.java`**
Custom exception used for invalid course data.

## 🔄 Application Flow

```text
                  ┌──────────────────────┐
                  │      MainApp         │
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
     ┌──────┼──────┐   ┌─────┼──────────┐
     │      │      │   │     │          │
   View   Enroll  Pay Create Update   Delete
  Profile Course Course Course Course  Course
            │
            ▼
       View Progress
```

## 💻 Technologies Used

* **Language:** Java
* **Application Type:** Console-based application
* **Data Structure:** Java `ArrayList`
* **Input:** `Scanner`
* **OOP:** Classes, inheritance, abstraction, interfaces, polymorphism
* **Exception Handling:** Custom checked exception

The course manager stores courses using a Java `List` backed by an `ArrayList`.

## ▶️ How to Run

### 1. Clone the repository

```bash
git clone <YOUR_GITHUB_REPOSITORY_URL>
```

### 2. Open the project

Open the project folder in **VS Code**, **IntelliJ IDEA**, **Eclipse**, or another Java IDE.

### 3. Compile the Java files

```bash
javac *.java
```

### 4. Run the application

```bash
java MainApp
```

## 🔐 Sample Login Credentials

The application contains sample users for demonstration.

### Student

```text
User ID: S101
Password: 1234
```

### Instructor

```text
User ID: I101
Password: 1234
```

These sample credentials are initialized in `MainApp.java`.

## 📸 Application Screenshots

### Main Menu
<img width="604" height="387" alt="image" src="https://github.com/user-attachments/assets/423eb2b7-e102-4a9f-a3e4-c02e8f82ed14" />

### Student Login
<img width="853" height="514" alt="image" src="https://github.com/user-attachments/assets/67c6d4da-07fc-4b54-8d20-382206d30e71" />


### Student Menu
<img width="1016" height="694" alt="image" src="https://github.com/user-attachments/assets/ce58f585-e10f-40ea-87da-a6f2ca78453e" />


### Course Listing
<img width="673" height="726" alt="image" src="https://github.com/user-attachments/assets/a950dd70-8ccf-46cd-af8d-028fd7c4fa6e" />


### Instructor Menu
<img width="601" height="432" alt="image" src="https://github.com/user-attachments/assets/f6613131-4c63-4297-a342-073a3cef1d25" />

### Payment
<img width="700" height="741" alt="image" src="https://github.com/user-attachments/assets/29978428-af8f-41dd-a4b1-dee6d6a9b476" />


## 📖 Example Courses

The application starts with the following sample courses:

| Course              | Price |
| ------------------- | ----: |
| Java Programming    |  ₹500 |
| Python Programming  |  ₹600 |
| Web Development     |  ₹800 |
| Database Management |  ₹700 |
| Data Structures     |  ₹900 |

## 💳 Payment

The payment functionality is implemented as a **simulation** rather than a real payment gateway.

When a student selects a course for payment, the application displays the course price and a successful payment message.

## ⚠️ Current Limitations

This is an educational console-based project, so it has some limitations:

* No graphical user interface
* No database integration
* Data is stored only during program execution
* Payment is simulated
* No real online payment integration
* No real-time course progress storage
* Basic authentication for demonstration purposes

## 🚀 Future Enhancements

Possible improvements include:

* Add a GUI or web-based frontend
* Connect the application to MySQL or MongoDB
* Add persistent user and course data
* Implement secure password handling
* Add real course completion tracking
* Add instructor-specific course ownership
* Integrate a real payment service
* Add search and filtering for courses
* Add administrator functionality

## 🎯 Learning Objectives

This project helped demonstrate how Java OOP concepts can be combined to build a small real-world-style application.

The main objectives were:

* Understand object-oriented design
* Apply inheritance and abstraction
* Practice interfaces and polymorphism
* Implement CRUD operations
* Handle exceptions
* Work with collections
* Build a menu-driven console application
* Understand relationships between Java classes

## 👩‍💻 Team Members
  Manognya Donthi
  Kalva Hasini
  Archana Bhashaveni
  Chintala Hasini
  Andhe SindhuPriya
  Chundu Mrudula
  Gundelli Varshitha
  E SaiRakshitha

B.Tech – Computer Science Engineering

Aspiring Software Engineer

---

⭐ If you found this project useful, consider giving the repository a star!
