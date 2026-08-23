import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;

public class UserManager {

    public void insertUser(User user) {

        String checkSql =
                "SELECT user_id FROM users WHERE user_id = ?";

        String insertSql =
                "INSERT INTO users "
                + "(user_id, name, age, password, role, "
                + "specialization, city, state, pincode) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            // Check whether the user already exists
            try (PreparedStatement checkPs =
                         con.prepareStatement(checkSql)) {

                checkPs.setString(1, user.getUserId());

                try (ResultSet rs =
                             checkPs.executeQuery()) {

                    if (rs.next()) {

                        System.out.println(
                                user.getUserId()
                                + " already exists in database."
                        );

                        return;
                    }
                }
            }

            // Insert new user
            try (PreparedStatement ps =
                         con.prepareStatement(insertSql)) {

                ps.setString(1, user.getUserId());
                ps.setString(2, user.getName());
                ps.setInt(3, user.getAge());
                ps.setString(4, user.getPassword());
                ps.setString(5, user.getRole());

                // Instructor
                if (user instanceof Instructor) {

                    Instructor instructor =
                            (Instructor) user;

                    ps.setString(
                            6,
                            instructor.getSpecialization()
                    );

                    ps.setNull(7, Types.VARCHAR);
                    ps.setNull(8, Types.VARCHAR);
                    ps.setNull(9, Types.VARCHAR);
                }

                // Student
                else if (user instanceof Student) {

                    Student student =
                            (Student) user;

                    Address address =
                            student.getAddress();

                    ps.setNull(6, Types.VARCHAR);

                    if (address != null) {

                        ps.setString(
                                7,
                                address.getCity()
                        );

                        ps.setString(
                                8,
                                address.getState()
                        );

                        ps.setString(
                                9,
                                address.getPincode()
                        );

                    } else {

                        ps.setNull(7, Types.VARCHAR);
                        ps.setNull(8, Types.VARCHAR);
                        ps.setNull(9, Types.VARCHAR);
                    }
                }

                ps.executeUpdate();

                System.out.println(
                        user.getRole()
                        + " added to database successfully!"
                );
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error while adding user to database."
            );

            e.printStackTrace();
        }
    }
}