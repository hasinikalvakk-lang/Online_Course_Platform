public abstract class Person {

    private String name;
    private int age;

    static String organization;

    // Static Block
    static {
        organization = "SRITW Online Course Platform";
        System.out.println("Static block in Person executed.");
    }

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Encapsulation
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    // Abstract method
    public abstract String getDetails();
}
