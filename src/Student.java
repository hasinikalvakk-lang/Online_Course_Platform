public class Student extends User {

    private String courseName;
    private Address address;

    // Composition:
    // Student HAS-A Address
    public Student(String name,
                   int age,
                   String userId,
                   String password,
                   String courseName,
                   Address address) {

        super(name, age, userId, password);

        this.courseName = courseName;
        this.address = address;
    }

    // Copy Constructor
    public Student(Student s) {

        super(
                s.getName(),
                s.getAge(),
                s.getUserId(),
                s.getPassword()
        );

        this.courseName = s.courseName;
        this.address = s.address;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    // Inner Class
    class Progress {

        private int completedLessons;
        private int totalLessons;

        public Progress(int completedLessons, int totalLessons) {
            this.completedLessons = completedLessons;
            this.totalLessons = totalLessons;
        }

        public double percentage() {

            if (totalLessons == 0) {
                return 0;
            }

            return ((double) completedLessons / totalLessons) * 100;
        }

        public void displayProgress() {

            System.out.println(
                    "Progress: "
                    + completedLessons
                    + "/"
                    + totalLessons
                    + " lessons"
            );

            System.out.println(
                    "Completion: "
                    + percentage()
                    + "%"
            );
        }
    }

    // Method Overriding
    @Override
    public String getRole() {
        return "Student";
    }

    @Override
    public String getDetails() {

        return "Student Name: " + getName()
                + "\nAge: " + getAge()
                + "\nUser ID: " + getUserId()
                + "\nCourse: " + courseName
                + "\nAddress: " + address;
    }

    @Override
    public String toString() {
        return getDetails();
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Student)) {
            return false;
        }

        Student s = (Student) obj;

        return getUserId().equals(s.getUserId());
    }
}
