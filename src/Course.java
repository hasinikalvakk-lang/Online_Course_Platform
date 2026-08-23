public class Course {

    private int courseId;
    private String courseName;
    private double price;
    private Instructor instructor;

    public Course(int courseId,
                  String courseName,
                  double price,
                  Instructor instructor) {

        this.courseId = courseId;
        this.courseName = courseName;
        this.price = price;
        this.instructor = instructor;
    }

    public int getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public double getPrice() {
        return price;
    }

    public Instructor getInstructor() {
        return instructor;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {

        return "\nCourse ID: " + courseId
                + "\nCourse Name: " + courseName
                + "\nPrice: ₹" + price
                + "\nInstructor: " + instructor.getName();
    }
}