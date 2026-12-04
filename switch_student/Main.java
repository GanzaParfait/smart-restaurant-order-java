import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

class Main {
    static Scanner input = new Scanner(System.in);
    static final String FILE_NAME = "students.txt";

    public static void main(String[] args) {
        int choice;

        do {
            displayMenu();
            System.out.print("\tChoose an option: ");
            choice = readNumber();

            switch (choice) {
                case 1:
                    addStudents();
                    break;
                case 2:
                    displayStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    System.out.println("\tGoodbye!");
                    break;
                default:
                    System.out.println("\tInvalid option, choose 1 to 4.");
            }
        } while (choice != 4);
    }

    static void displayMenu() {
        System.out.println("\n\t===== STUDENT REGISTRATION =====");
        System.out.println("\t1. Add Students");
        System.out.println("\t2. Display Students");
        System.out.println("\t3. Search Student");
        System.out.println("\t4. Exit");
    }

    // Option 1: register students using an array and a loop, then save them
    static void addStudents() {
        System.out.print("\tHow many students do you want to register? ");
        int count = readNumber();

        if (count <= 0) {
            System.out.println("\tNumber must be greater than 0.");
            return;
        }

        Student[] students = new Student[count];

        for (int i = 0; i < count; i++) {
            System.out.println("\n\t--- Student " + (i + 1) + " ---");

            String roll = readRollNumber(students, i);

            System.out.print("\tName: ");
            String name = input.nextLine().trim().replace(",", " ");

            char gender = readGender();

            students[i] = new Student(roll, name, gender);
        }

        saveStudents(students);
    }

    // Option 2: show all students stored in the file
    static void displayStudents() {
        int total = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            System.out.println("\n\tRoll Number\tName\t\tGender");
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                System.out.println("\t" + data[0] + "\t\t" + data[1] + "\t\t" + data[2]);
                total++;
            }
        } catch (IOException e) {
            // file not created yet
        }

        if (total == 0) {
            System.out.println("\n\tNo students registered yet.");
        } else {
            System.out.println("\n\tTotal students: " + total);
        }
    }

    // Option 3: search by roll number or name
    static void searchStudent() {
        System.out.print("\tEnter roll number or name: ");
        String keyword = input.nextLine().trim().toLowerCase();
        int found = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                boolean sameRoll = data[0].toLowerCase().contains(keyword);
                boolean sameName = data[1].toLowerCase().contains(keyword);

                if (!keyword.isEmpty() && (sameRoll || sameName)) {
                    if (found == 0) {
                        System.out.println("\n\tRoll Number\tName\t\tGender");
                    }
                    System.out.println("\t" + data[0] + "\t\t" + data[1] + "\t\t" + data[2]);
                    found++;
                }
            }
        } catch (IOException e) {
            // file not created yet
        }

        if (found == 0) {
            System.out.println("\n\tNo student found.");
        }
    }

    // Save the students at the end of students.txt (old records are kept)
    static void saveStudents(Student[] students) {
        try (FileWriter writer = new FileWriter(FILE_NAME, true)) {
            for (Student std : students) {
                writer.write(std.getRollNumber() + "," + std.getName() + "," + std.getGender() + "\n");
            }
            System.out.println("\n\t" + students.length + " student(s) saved in " + FILE_NAME);
        } catch (IOException e) {
            System.out.println("\tError: cannot write to " + FILE_NAME);
        }
    }

    // Ask for a roll number until it is not empty and not used before
    static String readRollNumber(Student[] students, int filled) {
        while (true) {
            System.out.print("\tRoll number: ");
            String roll = input.nextLine().trim().replace(",", "");

            if (roll.isEmpty()) {
                System.out.println("\tRoll number cannot be empty.");
            } else if (rollExists(roll, students, filled)) {
                System.out.println("\tThis roll number is already registered.");
            } else {
                return roll;
            }
        }
    }

    // Ask for gender until the user types M or F
    static char readGender() {
        while (true) {
            System.out.print("\tGender (M/F): ");
            String text = input.nextLine().trim().toUpperCase();

            if (text.equals("M") || text.equals("F")) {
                return text.charAt(0);
            }
            System.out.println("\tEnter M or F.");
        }
    }

    // Check the current array and the file for the same roll number
    static boolean rollExists(String roll, Student[] students, int filled) {
        for (int i = 0; i < filled; i++) {
            if (students[i].getRollNumber().equalsIgnoreCase(roll)) {
                return true;
            }
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.split(",")[0].equalsIgnoreCase(roll)) {
                    return true;
                }
            }
        } catch (IOException e) {
            // file not created yet
        }
        return false;
    }

    // Read a whole number, return -1 if the text is not a number
    static int readNumber() {
        try {
            return Integer.parseInt(input.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
