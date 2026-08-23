import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MainApp {

    static Scanner scanner =
            new Scanner(System.in);

    static CourseManager courseManager =
            new CourseManager();
    static EnrollmentManager enrollmentManager =
            new EnrollmentManager();

    static List<User> users =
            new ArrayList<>();

    public static void main(String[] args) {
    	DBConnection.getConnection();

        System.out.println(
            "=========================================="
        );

        System.out.println(
            "       ONLINE COURSE PLATFORM"
        );

        System.out.println(
            "=========================================="
        );

        // Creating Address
        Address address =
                new Address(
                    "Warangal",
                    "Telangana",
                    "506001"
                );

        // Creating Student
        Student student =
                new Student(
                    "Manognya",
                    21,
                    "S101",
                    "1234",
                    "Java",
                    address
                );

        // Creating Instructor
        Instructor instructor =
                new Instructor(
                    "Ravi",
                    35,
                    "I101",
                    "1234",
                    "Java Programming"
                );

        users.add(student);
        users.add(instructor);
        UserManager userManager = new UserManager();

        userManager.insertUser(student);
        userManager.insertUser(instructor);

        // Creating sample course
     // Creating sample courses
        try {

            courseManager.insert(
                "Java Programming",
                500,
                instructor
            );

            courseManager.insert(
                "Python Programming",
                600,
                instructor
            );

            courseManager.insert(
                "Web Development",
                800,
                instructor
            );

            courseManager.insert(
                "Database Management",
                700,
                instructor
            );

            courseManager.insert(
                "Data Structures",
                900,
                instructor
            );

        } catch (InvalidCourseException e) {

            System.out.println(
                "Error: " + e.getMessage()
            );
        }

        mainMenu();
    }

    // =====================================
    // MAIN MENU
    // =====================================

    static void mainMenu() {

        while (true) {

            System.out.println(
                "\n========== MAIN MENU =========="
            );

            System.out.println(
                "1. Student Login"
            );

            System.out.println(
                "2. Instructor Login"
            );

            System.out.println(
                "3. View Courses"
            );

        

            System.out.println(
                "4. Exit"
            );

            System.out.print(
                "Enter choice: "
            );

            int choice =
                    Integer.parseInt(
                        scanner.nextLine()
                    );

            switch (choice) {

            case 1:
                studentLogin();
                break;

            case 2:
                instructorLogin();
                break;

            case 3:
                courseManager.displayCourses();
                break;

            case 4:
                System.out.println("Thank you for using Online Course Platform!");
                return;

            default:
                System.out.println("Invalid choice.");            }
        }
    }

    // =====================================
    // STUDENT LOGIN
    // =====================================

    static void studentLogin() {

        System.out.println(
            "\n------ STUDENT LOGIN ------"
        );

        System.out.print(
            "User ID: "
        );

        String id =
                scanner.nextLine();

        System.out.print(
            "Password: "
        );

        String password =
                scanner.nextLine();

        for (User user : users) {

            if (user instanceof Student) {

                if (user.getUserId().equals(id)
                    &&
                    user.login(password)) {

                    Student student =
                            (Student) user;

                    studentMenu(student);

                    return;
                }
            }
        }

        System.out.println(
            "Invalid Student login."
        );
    }

    // =====================================
    // INSTRUCTOR LOGIN
    // =====================================

    static void instructorLogin() {

        System.out.println(
            "\n------ INSTRUCTOR LOGIN ------"
        );

        System.out.print(
            "User ID: "
        );

        String id =
                scanner.nextLine();

        System.out.print(
            "Password: "
        );

        String password =
                scanner.nextLine();

        for (User user : users) {

            if (user instanceof Instructor) {

                if (user.getUserId().equals(id)
                    &&
                    user.login(password)) {

                    Instructor instructor =
                            (Instructor) user;

                    instructorMenu(instructor);

                    return;
                }
            }
        }

        System.out.println(
            "Invalid Instructor login."
        );
    }

    // =====================================
    // STUDENT MENU
    // =====================================

    static void studentMenu(Student student) {

        while (true) {

            System.out.println(
                "\n====== STUDENT MENU ======"
            );

            System.out.println(
                "1. View Profile"
            );

            System.out.println(
                "2. View Courses"
            );

            System.out.println(
                "3. Enroll in Course"
            );

            System.out.println(
                "4. Make Payment"
            );

            System.out.println(
                "5. View Progress"
            );
            System.out.println(
                    "6. Update Progress"
                );

            System.out.println(
                "7. Logout"
            );

            System.out.print(
                "Enter choice: "
            );

            int choice =
                    Integer.parseInt(
                        scanner.nextLine()
                    );

            switch (choice) {

                case 1:

                    System.out.println(
                        "\n" + student.getDetails()
                    );

                    break;

                case 2:

                    courseManager.displayCourses();

                    break;

                case 3:

                    enroll(student);

                    break;

                case 4:

                    payment(student);

                    break;

                case 5:

                    enrollmentManager.displayEnrollments(
                            student.getUserId()
                    );

                    break;

                case 6:

                    System.out.print("Enter Course ID: ");

                    int courseId = Integer.parseInt(
                            scanner.nextLine()
                    );

                    System.out.print(
                            "Enter Progress (0 - 100): "
                    );

                    double progress = Double.parseDouble(
                            scanner.nextLine()
                    );

                    enrollmentManager.updateProgress(
                            student.getUserId(),
                            courseId,
                            progress
                    );

                    break;

                case 7:
                    return;

                default:

                    System.out.println(
                        "Invalid choice."
                    );
            }
        }
    }

    // =====================================
    // INSTRUCTOR MENU
    // =====================================

    static void instructorMenu(
            Instructor instructor) {

        while (true) {

            System.out.println(
                "\n====== INSTRUCTOR MENU ======"
            );

            System.out.println(
                "1. View Profile"
            );

            System.out.println(
                "2. Create Course"
            );

            System.out.println(
                "3. View Courses"
            );

            System.out.println(
                "4. Update Course"
            );

            System.out.println(
                "5. Delete Course"
            );

            System.out.println(
                "6. Logout"
            );

            System.out.print(
                "Enter choice: "
            );

            int choice =
                    Integer.parseInt(
                        scanner.nextLine()
                    );

            switch (choice) {

                case 1:

                    System.out.println(
                        "\n" +
                        instructor.getDetails()
                    );

                    break;

                case 2:

                    createCourse(instructor);

                    break;

                case 3:

                    courseManager.displayCourses();

                    break;

                case 4:

                    updateCourse();

                    break;

                case 5:

                    deleteCourse();

                    break;

                case 6:
                    return;

                default:

                    System.out.println(
                        "Invalid choice."
                    );
            }
        }
    }

    // =====================================
    // CREATE COURSE
    // =====================================

    static void createCourse(
            Instructor instructor) {

        System.out.print(
            "Enter Course Name: "
        );

        String name =
                scanner.nextLine();

        System.out.print(
            "Enter Course Price: "
        );

        double price =
                Double.parseDouble(
                    scanner.nextLine()
                );

        try {

            courseManager.insert(
                name,
                price,
                instructor
            );

            System.out.println(
                "Course created successfully!"
            );

        } catch (InvalidCourseException e) {

            System.out.println(
                "Error: " +
                e.getMessage()
            );
        }
    }

    // =====================================
    // ENROLL
    // =====================================

    static void enroll(Student student) {

        courseManager.displayCourses();

        System.out.print(
                "\nEnter Course ID: "
        );

        int id = Integer.parseInt(
                scanner.nextLine()
        );

        Course course =
                courseManager.fetch(id);

        if (course == null) {

            System.out.println(
                    "Course not found."
            );

            return;
        }

        enrollmentManager.enrollStudent(
                student.getUserId(),
                id
        );
    }

    // =====================================
    // PAYMENT
    // =====================================

    static void payment(Student student) {

        courseManager.displayCourses();

        System.out.print(
            "\nEnter Course ID: "
        );

        int id =
                Integer.parseInt(
                    scanner.nextLine()
                );

        Course course =
                courseManager.fetch(id);

        if (course == null) {

            System.out.println(
                "Course not found."
            );

            return;
        }

        PaymentGateway gateway =
                new PaymentGateway() {

                    @Override
                    public void pay(double amount) {

                        System.out.println(
                            "Processing payment..."
                        );

                        System.out.println(
                            "Amount: ₹" + amount
                        );

                        System.out.println(
                            "Payment Successful!"
                        );
                    }
                };

        gateway.pay(course.getPrice());

        gateway.paymentMessage();
    }

    // =====================================
    // UPDATE
    // =====================================

    static void updateCourse() {

        courseManager.displayCourses();

        System.out.print(
            "\nEnter Course ID: "
        );

        int id =
                Integer.parseInt(
                    scanner.nextLine()
                );

        Course course =
                courseManager.fetch(id);

        if (course == null) {

            System.out.println(
                "Course not found."
            );

            return;
        }

        System.out.print(
            "Enter new course name: "
        );

        String name =
                scanner.nextLine();

        System.out.print(
            "Enter new price: "
        );

        double price =
                Double.parseDouble(
                    scanner.nextLine()
                );

        course.setCourseName(name);
        course.setPrice(price);

        courseManager.update(course);

        System.out.println(
            "Course updated successfully!"
        );
    }

    // =====================================
    // DELETE
    // =====================================

    static void deleteCourse() {

        courseManager.displayCourses();

        System.out.print(
            "\nEnter Course ID: "
        );

        int id =
                Integer.parseInt(
                    scanner.nextLine()
                );

        courseManager.delete(id);

        System.out.println(
            "Course deleted successfully!"
        );
    }
}