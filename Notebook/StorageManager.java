import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class StorageManager implements StorageOperations {
    private final String fileName;

    public StorageManager(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public void writeNote(PersonalNote note) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))) {
            writer.write(note.getDetails());
            writer.newLine();
        } catch (IOException e) {
            throw new RuntimeException("Failed to save note: " + e.getMessage(), e);
        }
    }

    @Override
    public String loadNotes() {
        File file = new File(fileName);
        if (!file.exists()) {
            return "No saved notes found yet.";
        }

        StringBuilder content = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
        } catch (IOException e) {
            return "Error reading notes: " + e.getMessage();
        }

        String result = content.toString().trim();
        return result.isEmpty() ? "No saved notes found yet." : result;
    }
}