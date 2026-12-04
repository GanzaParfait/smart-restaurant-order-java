import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Main {

    private static final String FILE_NAME = "students.txt";
    private static final Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("===== STUDENT REGISTRATION SYSTEM =====");

        int count = readPositiveInt("Enter the number of students to register: ");

        // Array holding the students registered in this run
        Student[] students = new Student[count];

        // Loop for registration
        for (int i = 0; i < count; i++) {
            System.out.println("\n--- Student " + (i + 1) + " of " + count + " ---");
            students[i] = readStudent(students, i);
        }

        // Save the records in students.txt
        saveToFile(students);

        // Display all the registered students from the file
        displayFromFile();

        input.close();
    }

    // ---------- Input helpers ----------

    private static int readPositiveInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = input.nextLine().trim();
            try {
                int value = Integer.parseInt(text);
                if (value > 0) {
                    return value;
                }
                System.out.println("  Please enter a number greater than 0.");
            } catch (NumberFormatException e) {
                System.out.println("  Invalid number, try again.");
            }
        }
    }

    /** Keeps asking until valid, unique details are entered. */
    private static Student readStudent(Student[] students, int filled) {
        String rollNumber;
        while (true) {
            System.out.print("Roll number : ");
            rollNumber = input.nextLine().trim();
            if (rollNumber.isEmpty()) {
                System.out.println("  Roll number cannot be empty.");
            } else if (rollExists(rollNumber, students, filled)) {
                System.out.println("  This roll number is already registered, use another.");
            } else {
                break;
            }
        }

        String name;
        while (true) {
            System.out.print("Name        : ");
            name = input.nextLine().trim();
            if (!name.isEmpty()) {
                break;
            }
            System.out.println("  Name cannot be empty.");
        }

        char gender;
        while (true) {
            System.out.print("Gender (M/F): ");
            String text = input.nextLine().trim().toUpperCase();
            if (text.length() == 1 && (text.charAt(0) == 'M' || text.charAt(0) == 'F')) {
                gender = text.charAt(0);
                break;
            }
            System.out.println("  Enter M or F.");
        }

        return new Student(rollNumber, name, gender);
    }

    /** True if the roll number is already in this run's array or in students.txt. */
    private static boolean rollExists(String roll, Student[] students, int filled) {
        for (int i = 0; i < filled; i++) {
            if (students[i].getRollNumber().equalsIgnoreCase(roll)) {
                return true;
            }
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Student s = Student.fromFileLine(line);
                if (s != null && s.getRollNumber().equalsIgnoreCase(roll)) {
                    return true;
                }
            }
        } catch (IOException e) {
            // File does not exist yet: nothing registered before
        }
        return false;
    }

    // ---------- File handling ----------

    private static void saveToFile(Student[] students) {
        // true = append, so earlier registrations are kept
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            for (Student s : students) {
                writer.write(s.toFileLine());
                writer.newLine();
            }
            System.out.println("\n" + students.length + " student(s) saved to " + FILE_NAME);
        } catch (IOException e) {
            System.out.println("\nError: could not write to " + FILE_NAME + " (" + e.getMessage() + ")");
        }
    }

    private static void displayFromFile() {
        System.out.println("\n===== LIST OF REGISTERED STUDENTS (from " + FILE_NAME + ") =====");
        System.out.printf("%-4s %-12s %-25s %s%n", "No", "Roll number", "Name", "Gender");
        System.out.println("-----------------------------------------------------");

        int number = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Student s = Student.fromFileLine(line);
                if (s != null) {
                    number++;
                    System.out.printf("%-4d %s%n", number, s);
                }
            }
        } catch (IOException e) {
            System.out.println("Error: could not read " + FILE_NAME + " (" + e.getMessage() + ")");
            return;
        }

        if (number == 0) {
            System.out.println("No students registered yet.");
        } else {
            System.out.println("-----------------------------------------------------");
            System.out.println("Total registered: " + number);
        }
    }
}
