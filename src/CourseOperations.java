public interface CourseOperations {

    void insert(Course course)
            throws InvalidCourseException;

    void update(Course course);

    void delete(int courseId);

    Course fetch(int courseId);

    default void log(String message) {
        System.out.println(
                "COURSE LOG: " + message
        );
    }
}