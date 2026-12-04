/**
 * Student model.
 * Encapsulation: every field is private and is only reachable through
 * public getters and validated setters.
 */
public class Student {
    // Separator used when a student is stored as one line in students.txt
    public static final String SEPARATOR = "|";

    private String rollNumber;
    private String name;
    private char gender;

    public Student(String rollNumber, String name, char gender) {
        setRollNumber(rollNumber);
        setName(name);
        setGender(gender);
    }

    // ---------- Getters ----------
    public String getRollNumber() {
        return rollNumber;
    }

    public String getName() {
        return name;
    }

    public char getGender() {
        return gender;
    }

    // ---------- Setters (with validation) ----------
    public void setRollNumber(String rollNumber) {
        if (rollNumber == null || rollNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Roll number cannot be empty.");
        }
        this.rollNumber = clean(rollNumber);
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = clean(name);
    }

    public void setGender(char gender) {
        char g = Character.toUpperCase(gender);
        if (g != 'M' && g != 'F') {
            throw new IllegalArgumentException("Gender must be M or F.");
        }
        this.gender = g;
    }

    // ---------- File helpers ----------

    /** Converts this student to one line of text, e.g. "101|Remy|M". */
    public String toFileLine() {
        return rollNumber + SEPARATOR + name + SEPARATOR + gender;
    }

    /** Rebuilds a Student from a line written by toFileLine(). Returns null if the line is invalid. */
    public static Student fromFileLine(String line) {
        if (line == null || line.trim().isEmpty()) {
            return null;
        }
        String[] parts = line.split("\\|");
        if (parts.length != 3 || parts[2].trim().length() != 1) {
            return null;
        }
        try {
            return new Student(parts[0], parts[1], parts[2].trim().charAt(0));
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    /** Trims the text and removes the file separator so a record can never be corrupted. */
    private static String clean(String text) {
        return text.trim().replace(SEPARATOR, " ");
    }

    @Override
    public String toString() {
        return String.format("%-12s %-25s %s", rollNumber, name, gender);
    }
}
