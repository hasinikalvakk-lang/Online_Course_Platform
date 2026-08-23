import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class EnrollmentManager {

    public void enrollStudent(
            String studentId,
            int courseId) {

        String checkSql =
                "SELECT enrollment_id FROM enrollments "
                + "WHERE student_id = ? "
                + "AND course_id = ?";

        String insertSql =
                "INSERT INTO enrollments "
                + "(student_id, course_id, progress) "
                + "VALUES (?, ?, 0)";

        try (Connection con =
                     DBConnection.getConnection()) {

            // Check duplicate enrollment
            try (PreparedStatement checkPs =
                         con.prepareStatement(checkSql)) {

                checkPs.setString(1, studentId);
                checkPs.setInt(2, courseId);

                try (ResultSet rs =
                             checkPs.executeQuery()) {

                    if (rs.next()) {

                        System.out.println(
                                "Student is already enrolled "
                                + "in this course."
                        );

                        return;
                    }
                }
            }

            // Insert enrollment
            try (PreparedStatement ps =
                         con.prepareStatement(insertSql)) {

                ps.setString(1, studentId);
                ps.setInt(2, courseId);

                ps.executeUpdate();

                System.out.println(
                        "Enrollment successful!"
                );
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error during enrollment."
            );

            e.printStackTrace();
        }
    }

    public void displayEnrollments(
            String studentId) {

        String sql =
                "SELECT c.course_name, c.price, "
                + "e.progress "
                + "FROM enrollments e "
                + "JOIN courses c "
                + "ON e.course_id = c.course_id "
                + "WHERE e.student_id = ?";

        try (Connection con =
                     DBConnection.getConnection();
             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setString(1, studentId);

            try (ResultSet rs =
                         ps.executeQuery()) {

                boolean found = false;

                while (rs.next()) {

                    found = true;

                    System.out.println(
                            "\nCourse: "
                            + rs.getString("course_name")
                    );

                    System.out.println(
                            "Price: ₹"
                            + rs.getDouble("price")
                    );

                    System.out.println(
                            "Progress: "
                            + rs.getDouble("progress")
                            + "%"
                    );

                    System.out.println(
                            "----------------------"
                    );
                }

                if (!found) {

                    System.out.println(
                            "No enrollments found."
                    );
                }
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error displaying enrollments."
            );

            e.printStackTrace();
        }
    }

    public void updateProgress(
            String studentId,
            int courseId,
            double progress) {

        if (progress < 0 || progress > 100) {

            System.out.println(
                    "Progress must be between 0 and 100."
            );

            return;
        }

        String sql =
                "UPDATE enrollments "
                + "SET progress = ? "
                + "WHERE student_id = ? "
                + "AND course_id = ?";

        try (Connection con =
                     DBConnection.getConnection();
             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setDouble(1, progress);
            ps.setString(2, studentId);
            ps.setInt(3, courseId);

            int rowsUpdated =
                    ps.executeUpdate();

            if (rowsUpdated > 0) {

                System.out.println(
                        "Progress updated successfully!"
                );

            } else {

                System.out.println(
                        "Enrollment not found."
                );
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error updating progress."
            );

            e.printStackTrace();
        }
    }
}