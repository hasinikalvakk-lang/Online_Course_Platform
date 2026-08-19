# 📘 Online Course Platform — Project Documentation

## 1. Project Overview

The **Online Course Platform** is a console-based Java application developed to demonstrate the practical implementation of **Object-Oriented Programming (OOP)** concepts.

The application simulates a simple online learning platform where:

* Students can log in and view their profile.
* Students can view and enroll in courses.
* Students can make simulated payments.
* Students can view their learning progress.
* Instructors can log in and manage courses.
* Instructors can create, update, and delete courses.
* Courses contain information such as course ID, name, price, and instructor.

The main purpose of this project is to understand how multiple Java OOP concepts can work together in a real-world-style application.

---

# 2. Technologies Used

* **Programming Language:** Java
* **Application Type:** Console-Based Application
* **Collection:** `ArrayList`
* **Input Handling:** `Scanner`
* **Exception Handling:** Custom Exception
* **OOP:** Classes, Objects, Inheritance, Abstraction, Encapsulation, Polymorphism, Interfaces, Composition

---

# 3. Project File Structure

```text
OnlineCoursePlatform/
│
├── Address.java
├── Person.java
├── User.java
├── Student.java
├── Instructor.java
├── Course.java
├── CourseOperations.java
├── CourseManager.java
├── PaymentGateway.java
├── InvalidCourseException.java
└── MainApp.java
```

---

# 4. Role of Each File

## 4.1 Address.java

### Purpose

`Address` represents the address information of a user.

### Attributes

```java
private String city;
private String state;
private String pincode;
```

### OOP Concepts

* **Encapsulation**
* **Constructor**
* **Getter methods**
* **Method overriding (`toString()`)**

The fields are private and accessed through getter methods.

`Student` has an `Address`, demonstrating a **HAS-A relationship (Composition)**.

---

## 4.2 Person.java

### Purpose

`Person` is the base abstract class for people in the application.

It contains common information such as:

```java
private String name;
private int age;
```

### OOP Concepts

#### Abstraction

`Person` is declared as:

```java
public abstract class Person
```

It contains the abstract method:

```java
public abstract String getDetails();
```

The class provides common functionality while leaving the implementation of `getDetails()` to subclasses.

#### Encapsulation

The fields are private and accessed using:

```java
getName()
setName()
getAge()
setAge()
```

#### Static Block

The class also contains a static block that initializes the organization name.

```java
static {
    organization = "SRITW Online Course Platform";
}
```

---

# 5. User.java

## Purpose

`User` represents a common user account and extends `Person`.

```text
Person
   ↓
User
```

It adds:

```java
private String userId;
private String password;
```

### OOP Concepts

* **Inheritance**
* **Abstraction**
* **Encapsulation**
* **Method overriding through subclasses**

`User` is also abstract and defines:

```java
public abstract String getRole();
```

It provides common login functionality:

```java
public boolean login(String password)
```

This allows both students and instructors to use the same login mechanism.

---

# 6. Student.java

## Purpose

`Student` represents a student user.

```text
Person
   ↓
User
   ↓
Student
```

A student contains:

* Course information
* Address information
* User ID
* Password
* Name
* Age

### OOP Concepts

### 6.1 Inheritance

```java
public class Student extends User
```

Student inherits common properties and methods from `User`.

### 6.2 Composition

Student contains an `Address` object:

```java
private Address address;
```

This represents:

```text
Student HAS-A Address
```

### 6.3 Method Overriding

Student provides its own implementation of:

```java
getRole()
getDetails()
toString()
equals()
```

For example:

```java
@Override
public String getRole() {
    return "Student";
}
```

### 6.4 Copy Constructor

The class contains a copy constructor:

```java
public Student(Student s)
```

It creates a new student object using the data of an existing student.

### 6.5 Inner Class

`Student` contains an inner class called `Progress`.

```java
class Progress
```

It stores:

```java
completedLessons
totalLessons
```

and calculates completion percentage.

Example:

```text
Progress: 3 / 5 lessons
Completion: 60.0%
```

---

# 7. Instructor.java

## Purpose

`Instructor` represents an instructor user.

```text
Person
   ↓
User
   ↓
Instructor
```

It contains:

```java
private String specialization;
```

### OOP Concepts

* **Inheritance**
* **Encapsulation**
* **Method overriding**
* **Abstraction**

The instructor overrides:

```java
getRole()
getDetails()
toString()
```

Example:

```java
@Override
public String getRole() {
    return "Instructor";
}
```

---

# 8. Course.java

## Purpose

`Course` represents a course available on the platform.

Each course contains:

```text
Course ID
Course Name
Price
Instructor
```

The instructor is stored as an object:

```java
private Instructor instructor;
```

### OOP Concepts

* **Encapsulation**
* **Object composition/association**
* **Constructor**
* **Getters and setters**
* **Method overriding (`toString()`)**

The `toString()` method is overridden to display course information in a readable format.

---

# 9. CourseOperations.java

## Purpose

`CourseOperations` defines the operations that can be performed on courses.

```java
public interface CourseOperations
```

It declares:

```java
insert()
update()
delete()
fetch()
```

### OOP Concepts

### Interface

The interface provides a contract for course management operations.

### Default Interface Method

It also contains:

```java
default void log(String message)
```

This provides a default implementation for logging course operations.

---

# 10. CourseManager.java

## Purpose

`CourseManager` is responsible for managing the courses.

It implements:

```java
CourseOperations
```

Therefore:

```text
CourseOperations
        ▲
        │ implements
        │
CourseManager
```

Courses are stored using:

```java
List<Course> courses;
```

with:

```java
ArrayList
```

### Operations

The class supports:

* Insert course
* Update course
* Delete course
* Fetch course
* Display courses

### OOP Concepts

#### Interface Implementation

```java
public class CourseManager implements CourseOperations
```

#### Method Overloading

There are two `insert()` methods:

```java
insert(String courseName, double price, Instructor instructor)
```

and:

```java
insert(Course course)
```

The same method name is used with different parameters.

This demonstrates **method overloading**.

#### Encapsulation

The course list is private:

```java
private List<Course> courses;
```

#### Static Variable

The class maintains a static course count:

```java
private static int courseCount = 0;
```

This keeps track of the number of created course IDs.

#### Exception Handling

Invalid courses are rejected using:

```java
InvalidCourseException
```

---

# 11. InvalidCourseException.java

## Purpose

This class represents a custom exception for invalid course information.

```java
public class InvalidCourseException extends Exception
```

It is used when:

* Course is null
* Course name is empty
* Course price is negative

Example:

```java
throw new InvalidCourseException(
    "Course name cannot be empty."
);
```

### OOP Concepts

* **Inheritance**

`InvalidCourseException` inherits from Java's `Exception` class.

* **Custom Exception Handling**

This allows the application to provide meaningful error messages.

---

# 12. PaymentGateway.java

## Purpose

`PaymentGateway` defines the payment operation.

```java
public interface PaymentGateway
```

It contains:

```java
void pay(double amount);
```

and a default method:

```java
default void paymentMessage()
```

### OOP Concepts

* **Interface**
* **Abstraction**
* **Default interface method**
* **Polymorphism**

In `MainApp`, the interface is implemented using an anonymous class.

```java
PaymentGateway gateway = new PaymentGateway() {
    @Override
    public void pay(double amount) {
        ...
    }
};
```

The payment is simulated and does not connect to a real payment service.

---

# 13. MainApp.java

## Purpose

`MainApp` is the main entry point of the application.

It controls the overall program flow.

It is responsible for:

* Creating sample objects
* Creating sample courses
* Displaying menus
* Student login
* Instructor login
* Student operations
* Instructor operations
* Course operations
* Enrollment
* Payment
* Progress display

The application starts from:

```java
public static void main(String[] args)
```

---

# 14. OOP Concepts Used in the Project

| OOP Concept        | Where It Is Used                                                         |
| ------------------ | ------------------------------------------------------------------------ |
| Encapsulation      | `Person`, `User`, `Student`, `Instructor`, `Course`, `Address`           |
| Inheritance        | `User extends Person`, `Student extends User`, `Instructor extends User` |
| Abstraction        | `Person`, `User`, `CourseOperations`, `PaymentGateway`                   |
| Polymorphism       | Method overriding and interface implementation                           |
| Method Overloading | `CourseManager.insert()`                                                 |
| Method Overriding  | `getRole()`, `getDetails()`, `toString()`, `equals()`                    |
| Interface          | `CourseOperations`, `PaymentGateway`                                     |
| Composition        | `Student` HAS-A `Address`                                                |
| Inner Class        | `Student.Progress`                                                       |
| Copy Constructor   | `Student(Student s)`                                                     |
| Static Block       | `Person`                                                                 |
| Static Variable    | `CourseManager.courseCount`                                              |
| Custom Exception   | `InvalidCourseException`                                                 |
| Anonymous Class    | `PaymentGateway` implementation                                          |

---

# 15. Class Relationship

The major class hierarchy is:

```text
                    Person
                      │
                  <<abstract>>
                      │
                      ▼
                    User
                  <<abstract>>
                   /       \
                  /         \
                 ▼           ▼
             Student     Instructor
                 │
                 │ HAS-A
                 ▼
              Address


Instructor
     │
     │ associated with
     ▼
   Course
     ▲
     │ managed by
     │
CourseManager
     │
     │ implements
     ▼
CourseOperations
```

Payment is handled through:

```text
Student
   │
   │ makes payment
   ▼
PaymentGateway
   │
   │ implemented by
   ▼
Anonymous Class
```

---

# 16. Application Flow

## Step 1 — Application Starts

The program starts from:

```java
MainApp.main()
```

The application creates:

* Address
* Student
* Instructor
* Sample courses

The users are stored in a list.

---

## Step 2 — Sample Courses Are Created

The application creates five initial courses:

```text
1. Java Programming
2. Python Programming
3. Web Development
4. Database Management
5. Data Structures
```

Each course contains an instructor and a price.

---

# 17. Main Menu Flow

After initialization, the main menu is displayed:

```text
========== MAIN MENU ==========

1. Student Login
2. Instructor Login
3. View Courses
4. Exit
```

The user's choice determines the next operation.

```text
                 Main Menu
                     │
        ┌────────────┼────────────┐
        │            │            │
        ▼            ▼            ▼
 Student Login  Instructor Login  View Courses
        │            │
        ▼            ▼
 Student Menu   Instructor Menu
```

---

# 18. Student Flow

When the user selects:

```text
1. Student Login
```

The application asks for:

```text
User ID
Password
```

The application checks whether the user is a `Student` and verifies the password.

If authentication succeeds, the Student Menu is displayed.

```text
====== STUDENT MENU ======

1. View Profile
2. View Courses
3. Enroll in Course
4. Make Payment
5. View Progress
6. Logout
```

---

# 19. Student Enrollment Flow

The student selects:

```text
3. Enroll in Course
```

The application:

1. Displays available courses.
2. Requests a Course ID.
3. Searches for the course using `CourseManager`.
4. If the course exists, enrollment is displayed as successful.
5. If the course does not exist, `"Course not found"` is displayed.

Flow:

```text
Student
   │
   ▼
View Courses
   │
   ▼
Enter Course ID
   │
   ▼
CourseManager.fetch()
   │
   ├── Course Found ──► Enrollment Successful
   │
   └── Not Found ─────► Error Message
```

---

# 20. Student Payment Flow

The student selects:

```text
4. Make Payment
```

The application:

1. Displays available courses.
2. Requests a Course ID.
3. Fetches the course.
4. Gets the course price.
5. Creates a `PaymentGateway` implementation.
6. Processes the payment simulation.
7. Displays a successful payment message.

Flow:

```text
Student
   │
   ▼
Select Course
   │
   ▼
CourseManager.fetch()
   │
   ▼
Get Course Price
   │
   ▼
PaymentGateway
   │
   ▼
Process Payment
   │
   ▼
Payment Successful
```

---

# 21. Student Progress Flow

The student selects:

```text
5. View Progress
```

A `Progress` inner class object is created.

Example:

```text
Completed Lessons = 3
Total Lessons = 5
```

The percentage is calculated as:

```text
(Completed Lessons / Total Lessons) × 100
```

Result:

```text
Progress: 3 / 5 lessons
Completion: 60.0%
```

This demonstrates the use of an **inner class**.

---

# 22. Instructor Flow

When the user selects:

```text
2. Instructor Login
```

The application verifies the instructor credentials.

After successful login, the Instructor Menu is displayed:

```text
====== INSTRUCTOR MENU ======

1. View Profile
2. Create Course
3. View Courses
4. Update Course
5. Delete Course
6. Logout
```

---

# 23. Course Creation Flow

The instructor selects:

```text
2. Create Course
```

The application requests:

```text
Course Name
Course Price
```

Then:

```text
MainApp
   │
   ▼
createCourse()
   │
   ▼
CourseManager.insert()
   │
   ▼
Validation
   │
   ├── Valid ──► Course Added
   │
   └── Invalid ► InvalidCourseException
```

The course is assigned a unique course ID using the static `courseCount` variable.

---

# 24. Course Update Flow

The instructor selects:

```text
4. Update Course
```

The application:

1. Displays courses.
2. Requests Course ID.
3. Finds the course.
4. Requests a new course name.
5. Requests a new price.
6. Updates the course.

Flow:

```text
Instructor
    │
    ▼
Select Course ID
    │
    ▼
CourseManager.fetch()
    │
    ▼
Update Name & Price
    │
    ▼
CourseManager.update()
    │
    ▼
Course Updated
```

---

# 25. Course Delete Flow

The instructor selects:

```text
5. Delete Course
```

The application:

1. Displays courses.
2. Requests Course ID.
3. Searches for the course.
4. Removes the course from the list.

Flow:

```text
Instructor
    │
    ▼
Enter Course ID
    │
    ▼
CourseManager.delete()
    │
    ▼
Course Removed
```

---

# 26. Complete Project Flow

The overall application flow can be summarized as:

```text
                         START
                           │
                           ▼
                      MainApp.main()
                           │
                           ▼
                   Create Sample Data
                           │
                           ▼
                       Main Menu
                           │
             ┌─────────────┼─────────────┐
             │             │             │
             ▼             ▼             ▼
       Student Login  Instructor Login  View Courses
             │             │
             ▼             ▼
       Student Menu   Instructor Menu
             │             │
      ┌──────┼──────┐    ┌─┼─────────────┐
      │      │      │    │ │      │      │
      ▼      ▼      ▼    ▼ ▼      ▼      ▼
   Profile Courses Enroll Create View Update Delete
                     │       Course Courses Course Course
                     │
                     ▼
                  Payment
                     │
                     ▼
                  Progress
                     │
                     ▼
                   Logout
                     │
                     ▼
                Main Menu
```

---

# 27. How OOP Works Together

The important aspect of this project is that the OOP concepts are not implemented separately. They work together.

For example:

```text
Person
   ↓
User
   ↓
Student
```

This demonstrates inheritance.

At the same time, the classes use encapsulation by keeping their fields private.

```text
Student
   ↓
Address
```

demonstrates composition.

Meanwhile:

```text
CourseManager
      ↓
CourseOperations
```

demonstrates interface implementation.

And:

```text
PaymentGateway
      ↓
Anonymous Implementation
```

demonstrates abstraction and polymorphism.

Therefore, the project demonstrates how different OOP concepts can be combined to design a modular Java application.

---

# 28. Data Storage

The project uses an in-memory collection:

```java
List<Course> courses = new ArrayList<>();
```

Courses exist only while the application is running.

No external database is currently used.

Therefore, restarting the application resets the course data to the initial sample data.

---

# 29. Error Handling

The project uses a custom checked exception:

```java
InvalidCourseException
```

It validates course information.

Examples of invalid input include:

```text
Course = null
Course name = empty
Course price < 0
```

The exception is caught and an appropriate error message is displayed.

---

# 30. Key Learning Outcomes

Through this project, the following concepts were practiced:

* Designing classes and objects
* Encapsulation
* Inheritance
* Abstraction
* Polymorphism
* Interfaces
* Method overloading
* Method overriding
* Composition
* Inner classes
* Constructors and copy constructors
* Static members and static blocks
* Collections
* Exception handling
* CRUD operations
* Menu-driven application design

---

# 31. Future Improvements

The current project is a console-based educational implementation. It can be extended by adding:

* Database integration
* Graphical or web-based interface
* Secure password storage
* Persistent student enrollment data
* Persistent course progress
* Real payment integration
* Course search and filtering
* Administrator role
* Course completion functionality
* Better input validation

---

# 32. Conclusion

The **Online Course Platform** demonstrates how Java Object-Oriented Programming concepts can be applied to build a small, structured, real-world-style application.

The project combines inheritance, abstraction, encapsulation, polymorphism, interfaces, composition, exception handling, and collections into a single console-based system.

The main objective of the project is not to provide a production-ready online learning platform, but to demonstrate how Java OOP concepts can be used together to solve a practical problem and organize a software application into reusable classes and components.
