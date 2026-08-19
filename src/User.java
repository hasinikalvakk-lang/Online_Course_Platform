
public abstract class User extends Person {

    private String userId;
    private String password;

    public User(String name, int age, String userId, String password) {
        super(name, age);
        this.userId = userId;
        this.password = password;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean login(String password) {
        return this.password.equals(password);
    }

    public abstract String getRole();
}
