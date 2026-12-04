public class Student {
    String rollNumber;
    String name;
    char gender;
    String dateOfBirth;
    String academicYear;
    String faculty;
    String studentClass;

    public Student(String rollNumber, String name, char gender, String dateOfBirth,
                   String academicYear, String faculty, String studentClass) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.gender = gender;
        this.dateOfBirth = dateOfBirth;
        this.academicYear = academicYear;
        this.faculty = faculty;
        this.studentClass = studentClass;
    }

    public void displayStudent(int number) {
        System.out.println("\n--- Student #" + number + " ---");
        System.out.println("Roll Number   : " + rollNumber);
        System.out.println("Name          : " + name);
        System.out.println("Gender        : " + gender);
        System.out.println("Date of Birth : " + dateOfBirth);
        System.out.println("Academic Year : " + academicYear);
        System.out.println("Faculty       : " + faculty);
        System.out.println("Class         : " + studentClass);
    }
}