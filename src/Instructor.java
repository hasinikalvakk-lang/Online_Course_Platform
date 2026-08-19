
public class Instructor extends User {

    private String specialization;

    public Instructor(String name,
                      int age,
                      String userId,
                      String password,
                      String specialization) {

        super(name, age, userId, password);

        this.specialization = specialization;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    @Override
    public String getRole() {
        return "Instructor";
    }

    @Override
    public String getDetails() {

        return "Instructor Name: " + getName()
                + "\nAge: " + getAge()
                + "\nUser ID: " + getUserId()
                + "\nSpecialization: " + specialization;
    }

    @Override
    public String toString() {
        return getDetails();
    }
}
