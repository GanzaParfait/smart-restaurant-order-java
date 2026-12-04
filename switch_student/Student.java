public class Student {
    private String rollNumber;
    private String name;
    private char gender;

    public Student(String rollNumber, String name, char gender) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.gender = gender;
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public String getName() {
        return name;
    }

    public char getGender() {
        return gender;
    }
}
