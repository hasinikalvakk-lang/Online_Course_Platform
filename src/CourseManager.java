import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CourseManager implements CourseOperations {

    public static final String PLATFORM_NAME =
            "SRITW ONLINE COURSE PLATFORM";

    // Method Overloading
    public void insert(String courseName,
                       double price,
                       Instructor instructor)
            throws InvalidCourseException {

        Course course = new Course(
                0,
                courseName,
                price,
                instructor
        );

        insert(course);
    }

    // Insert course into MySQL
    @Override
    public void insert(Course course)
            throws InvalidCourseException {

        // Validation
        if (course == null) {
            throw new InvalidCourseException(
                    "Course cannot be null."
            );
        }

        if (course.getCourseName() == null ||
                course.getCourseName().isEmpty()) {

            throw new InvalidCourseException(
                    "Course name cannot be empty."
            );
        }

        if (course.getPrice() < 0) {
            throw new InvalidCourseException(
                    "Course price cannot be negative."
            );
        }

        String checkSql =
                "SELECT course_id FROM courses "
                + "WHERE course_name = ? "
                + "AND instructor_id = ?";

        String insertSql =
                "INSERT INTO courses "
                + "(course_name, price, instructor_id) "
                + "VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            // Check if course already exists
            try (PreparedStatement checkPs =
                         con.prepareStatement(checkSql)) {

                checkPs.setString(
                        1,
                        course.getCourseName()
                );

                checkPs.setString(
                        2,
                        course.getInstructor().getUserId()
                );

                try (ResultSet rs =
                             checkPs.executeQuery()) {

                    if (rs.next()) {

                        System.out.println(
                                "Course already exists: "
                                + course.getCourseName()
                        );

                        return;
                    }
                }
            }

            // Insert new course
            try (PreparedStatement ps =
                         con.prepareStatement(insertSql)) {

                ps.setString(
                        1,
                        course.getCourseName()
                );

                ps.setDouble(
                        2,
                        course.getPrice()
                );

                ps.setString(
                        3,
                        course.getInstructor().getUserId()
                );

                ps.executeUpdate();

                log(
                        "Course inserted: "
                        + course.getCourseName()
                );
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error inserting course."
            );

            e.printStackTrace();
        }
    }

    // Update course
    @Override
    public void update(Course course) {

        String sql =
                "UPDATE courses "
                + "SET course_name = ?, price = ? "
                + "WHERE course_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setString(
                    1,
                    course.getCourseName()
            );

            ps.setDouble(
                    2,
                    course.getPrice()
            );

            ps.setInt(
                    3,
                    course.getCourseId()
            );

            int rowsUpdated = ps.executeUpdate();

            if (rowsUpdated > 0) {

                log(
                        "Course updated: "
                        + course.getCourseName()
                );

            } else {

                System.out.println(
                        "Course not found."
                );
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error updating course."
            );

            e.printStackTrace();
        }
    }

    // Delete course
    @Override
    public void delete(int courseId) {

        String sql =
                "DELETE FROM courses "
                + "WHERE course_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setInt(1, courseId);

            int rowsDeleted = ps.executeUpdate();

            if (rowsDeleted > 0) {

                log(
                        "Course deleted successfully."
                );

            } else {

                System.out.println(
                        "Course not found."
                );
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error deleting course."
            );

            e.printStackTrace();
        }
    }

    // Fetch one course
    @Override
    public Course fetch(int courseId) {

        String sql =
                "SELECT c.course_id, c.course_name, "
                + "c.price, c.instructor_id, "
                + "u.name, u.age, u.password, "
                + "u.specialization "
                + "FROM courses c "
                + "JOIN users u "
                + "ON c.instructor_id = u.user_id "
                + "WHERE c.course_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setInt(1, courseId);

            try (ResultSet rs =
                         ps.executeQuery()) {

                if (rs.next()) {

                    Instructor instructor =
                            new Instructor(
                                    rs.getString("name"),
                                    rs.getInt("age"),
                                    rs.getString(
                                            "instructor_id"
                                    ),
                                    rs.getString("password"),
                                    rs.getString(
                                            "specialization"
                                    )
                            );

                    return new Course(
                            rs.getInt("course_id"),
                            rs.getString("course_name"),
                            rs.getDouble("price"),
                            instructor
                    );
                }
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error fetching course."
            );

            e.printStackTrace();
        }

        return null;
    }

    // Display all courses
    public void displayCourses() {

        String sql =
                "SELECT c.course_id, c.course_name, "
                + "c.price, u.name "
                + "FROM courses c "
                + "JOIN users u "
                + "ON c.instructor_id = u.user_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                     con.prepareStatement(sql);
             ResultSet rs =
                     ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println(
                        "\nCourse ID: "
                        + rs.getInt("course_id")
                );

                System.out.println(
                        "Course Name: "
                        + rs.getString("course_name")
                );

                System.out.println(
                        "Price: ₹"
                        + rs.getDouble("price")
                );

                System.out.println(
                        "Instructor: "
                        + rs.getString("name")
                );

                System.out.println(
                        "------------------------"
                );
            }

            if (!found) {

                System.out.println(
                        "No courses available."
                );
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error displaying courses."
            );

            e.printStackTrace();
        }
    }

    // Course count from database
    public static int getCourseCount() {

        String sql =
                "SELECT COUNT(*) FROM courses";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                     con.prepareStatement(sql);
             ResultSet rs =
                     ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return 0;
    }
}