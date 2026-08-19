# 🎤 Online Course Platform — Viva Questions & Answers

This document contains the important viva questions for the **Online Course Platform**, a console-based Java project developed to demonstrate Object-Oriented Programming concepts.

---

# 1. Project Basics

### Q1. What is your project?

**Answer:**
Our project is an **Online Course Platform**, a console-based Java application that allows students and instructors to perform different course-related operations.

---

### Q2. What is the main objective of the project?

**Answer:**
The main objective is to demonstrate Java OOP concepts by implementing a simple real-world application involving students, instructors, courses, payments, and progress tracking.

---

### Q3. What are the main features?

**Answer:**

* Student login
* Instructor login
* View profile
* View courses
* Course enrollment
* Payment simulation
* Progress tracking
* Course creation
* Course update
* Course deletion

---

### Q4. Why did you choose this project?

**Answer:**
We chose an online course platform because it provides different entities and relationships that allow us to practically implement OOP concepts such as inheritance, abstraction, encapsulation, polymorphism, and interfaces.

---

### Q5. Is this a real online course platform?

**Answer:**
No. It is a console-based educational project. Data is stored in memory and payment is simulated.

---

# 2. Project Structure

### Q6. What are the main files in your project?

**Answer:**

```text
Address.java
Person.java
User.java
Student.java
Instructor.java
Course.java
CourseOperations.java
CourseManager.java
PaymentGateway.java
InvalidCourseException.java
MainApp.java
```

---

### Q7. What is the role of `MainApp.java`?

**Answer:**
`MainApp` is the entry point of the application. It creates the initial objects, initializes sample courses, displays menus, handles login, and controls the overall application flow.

---

### Q8. What is the role of `CourseManager`?

**Answer:**
`CourseManager` manages the courses and performs CRUD operations such as inserting, fetching, updating, deleting, and displaying courses.

---

### Q9. Why did you divide the project into multiple classes?

**Answer:**
We divided the project based on responsibilities. This makes the code more organized, readable, reusable, and easier to maintain.

---

# 3. OOP Concepts

### Q10. What OOP concepts did you use?

**Answer:**

* Encapsulation
* Inheritance
* Abstraction
* Polymorphism
* Method overloading
* Method overriding
* Interfaces
* Composition
* Inner class
* Copy constructor

---

### Q11. Where did you use encapsulation?

**Answer:**
We use private fields with public getters and setters.

For example, `Course` has private fields such as `courseId`, `courseName`, and `price`.

---

### Q12. Where did you use inheritance?

**Answer:**

```text
Person
   ↓
User
  / \
 ↓   ↓
Student  Instructor
```

`User` extends `Person`, and `Student` and `Instructor` extend `User`.

---

### Q13. Why did you use inheritance?

**Answer:**
Student and Instructor share common properties such as name, age, user ID, password, and login functionality. Inheritance allows us to reuse this common functionality.

---

### Q14. Where did you use abstraction?

**Answer:**
We used abstraction through the abstract classes `Person` and `User`, and through the interfaces `CourseOperations` and `PaymentGateway`.

---

### Q15. Why is `Person` an abstract class?

**Answer:**
`Person` contains common information such as name and age, but it represents a general person. We don't need to create a generic Person object directly, so it is abstract.

---

### Q16. Why is `User` an abstract class?

**Answer:**
Student and Instructor are different types of users. `User` provides common functionality while allowing subclasses to provide their own implementation of `getRole()` and `getDetails()`.

---

### Q17. Where did you use polymorphism?

**Answer:**
We use polymorphism through method overriding and interface implementations. For example, Student and Instructor provide different implementations of `getRole()` and `getDetails()`.

---

### Q18. Where did you use method overloading?

**Answer:**
In `CourseManager`, we have two `insert()` methods:

```text
insert(String, double, Instructor)
insert(Course)
```

They have the same name but different parameters.

---

### Q19. Where did you use method overriding?

**Answer:**
`Student` and `Instructor` override methods such as `getRole()`, `getDetails()`, and `toString()`.

---

### Q20. What is the difference between overloading and overriding?

**Answer:**

**Overloading:** Same method name with different parameters.

**Overriding:** A child class provides its own implementation of a parent class method.

---

# 4. Interfaces

### Q21. Which interfaces did you use?

**Answer:**

* `CourseOperations`
* `PaymentGateway`

---

### Q22. Why did you create `CourseOperations`?

**Answer:**
It defines the operations required for course management, such as insert, update, delete, and fetch. `CourseManager` provides their implementation.

---

### Q23. Why did you use an interface for `PaymentGateway`?

**Answer:**
It provides abstraction for payment processing. In the future, different payment implementations could be created without changing the rest of the application.

---

### Q24. What is a default method?

**Answer:**
A default method is an interface method that already contains an implementation. Our project uses default methods in `CourseOperations` and `PaymentGateway`.

---

# 5. Class Relationships

### Q25. Where did you use composition?

**Answer:**
`Student` contains an `Address` object:

```text
Student HAS-A Address
```

This demonstrates a HAS-A relationship.

---

### Q26. What is the difference between IS-A and HAS-A?

**Answer:**

```text
Student IS-A User       → Inheritance

Student HAS-A Address   → Composition
```

---

### Q27. What is the relationship between Course and Instructor?

**Answer:**
A `Course` contains an `Instructor` object, so the course is associated with an instructor.

---

# 6. Course Management

### Q28. What CRUD operations are implemented?

**Answer:**

| Operation | Implementation       |
| --------- | -------------------- |
| Create    | Insert course        |
| Read      | Fetch/display course |
| Update    | Update course        |
| Delete    | Delete course        |

---

### Q29. Why did you use `ArrayList`?

**Answer:**
We used `ArrayList` because the number of courses and users can change dynamically during program execution.

---

### Q30. Is the data stored permanently?

**Answer:**
No. The data is stored in memory using `ArrayList`. When the program terminates, the data is lost.

---

### Q31. How is a course ID generated?

**Answer:**
A static `courseCount` variable is incremented whenever a new course is created, and its value is used as the course ID.

---

### Q32. What happens if a course does not exist?

**Answer:**
`CourseManager.fetch()` returns `null`, and the application displays `"Course not found."`

---

# 7. Exception Handling

### Q33. Why did you create `InvalidCourseException`?

**Answer:**
It is a custom exception used to handle invalid course information.

---

### Q34. When is `InvalidCourseException` thrown?

**Answer:**
It is thrown when:

* The course is null
* Course name is empty
* Course price is negative

---

### Q35. Why use a custom exception instead of a normal exception?

**Answer:**
A custom exception provides a meaningful name and makes the error specific to the application's course validation.

---

# 8. Student & Instructor Functionality

### Q36. What can a student do?

**Answer:**

```text
View Profile
View Courses
Enroll in Course
Make Payment
View Progress
Logout
```

---

### Q37. What can an instructor do?

**Answer:**

```text
View Profile
Create Course
View Courses
Update Course
Delete Course
Logout
```

---

### Q38. How does login work?

**Answer:**
The application takes a user ID and password, searches the users list, checks the user's type, and calls the `login()` method to verify the password.

---

# 9. Special Java Concepts

### Q39. Why did you use an inner `Progress` class?

**Answer:**
`Progress` is closely related to a Student and is used to represent the student's learning progress, so we implemented it as an inner class inside `Student`.

---

### Q40. What is a copy constructor and where did you use it?

**Answer:**
A copy constructor creates an object using another object's data. We implemented `Student(Student s)` in the `Student` class.

---

# ⭐ Most Important Question

### Q41. Explain your project and the OOP concepts used.

**Answer:**

> Our project is a console-based Online Course Platform developed using Java. It has two main types of users: Students and Instructors. Students can log in, view courses, enroll, make simulated payments, and view their progress. Instructors can create, update, view, and delete courses.
>
> We used an abstract `Person` class as the base class, and `User` extends `Person`. `Student` and `Instructor` extend `User`, demonstrating inheritance. We used private fields with getters and setters for encapsulation.
>
> We used abstraction through abstract classes and interfaces, polymorphism through method overriding, and method overloading through the two `insert()` methods in `CourseManager`. We also used composition because Student has an Address, an inner Progress class, a copy constructor, and a custom exception called `InvalidCourseException`.
>
> `CourseManager` implements `CourseOperations` and manages courses using an `ArrayList`. `MainApp` controls the overall application flow.

---
