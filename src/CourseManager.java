import java.util.ArrayList;
import java.util.List;

public class CourseManager implements CourseOperations {

    private List<Course> courses;

    private static int courseCount = 0;

    public static final String PLATFORM_NAME =
            "SRITW ONLINE COURSE PLATFORM";

    public CourseManager() {
        courses = new ArrayList<>();
    }

    // Method Overloading
    public void insert(String courseName,
                       double price,
                       Instructor instructor)
            throws InvalidCourseException {

        Course course = new Course(
                ++courseCount,
                courseName,
                price,
                instructor
        );

        insert(course);
    }

    // Interface method
    @Override
    public void insert(Course course)
            throws InvalidCourseException {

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

        courses.add(course);

        log(
                "Course inserted: "
                + course.getCourseName()
        );
    }

    @Override
    public void update(Course course) {

        for (Course c : courses) {

            if (c.getCourseId() ==
                course.getCourseId()) {

                c.setCourseName(
                        course.getCourseName()
                );

                c.setPrice(
                        course.getPrice()
                );

                log(
                        "Course updated: "
                        + course.getCourseName()
                );

                return;
            }
        }

        System.out.println(
                "Course not found."
        );
    }

    @Override
    public void delete(int courseId) {

        Course courseToDelete = null;

        for (Course course : courses) {

            if (course.getCourseId() == courseId) {

                courseToDelete = course;
                break;
            }
        }

        if (courseToDelete != null) {

            courses.remove(courseToDelete);

            log(
                    "Course deleted: "
                    + courseToDelete.getCourseName()
            );

        } else {

            System.out.println(
                    "Course not found."
            );
        }
    }

    @Override
    public Course fetch(int courseId) {

        for (Course course : courses) {

            if (course.getCourseId() == courseId) {
                return course;
            }
        }

        return null;
    }

    public void displayCourses() {

        if (courses.isEmpty()) {

            System.out.println(
                    "No courses available."
            );

            return;
        }

        for (Course course : courses) {
            System.out.println(course);
        }
    }

    public static int getCourseCount() {
        return courseCount;
    }
}
