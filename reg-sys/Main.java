import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("How many students are going to register? ");
        int count = input.nextInt();
        input.nextLine(); // consume the leftover newline

        Student[] students = new Student[count];

        for (int i = 0; i < count; i++) {
            System.out.println("\nEnter details for student " + (i + 1) + ":");
            
            System.out.print("Roll Number: ");
            String rollNumber = input.nextLine();

            System.out.print("Name: ");
            String name = input.nextLine();

            System.out.print("Gender (M/F): ");
            char gender = input.nextLine().charAt(0);

            System.out.print("Date of Birth: ");
            String dateOfBirth = input.nextLine();

            System.out.print("Academic Year: ");
            String academicYear = input.nextLine();

            System.out.print("Faculty: ");
            String faculty = input.nextLine();

            System.out.print("Class: ");
            String studentClass = input.nextLine();

            students[i] = new Student(
                rollNumber, name, gender, dateOfBirth,
                academicYear, faculty, studentClass
            );
        }

        System.out.println("\n========================================");
        System.out.println("       LIST OF REGISTERED STUDENTS      ");
        System.out.println("========================================");

        for (int i = 0; i < students.length; i++) {
            students[i].displayStudent(i + 1);
        }

        input.close();
    }
}