import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    private static final String FILE_NAME = "vehicles.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n========================================");
            System.out.println("      VEHICLE REGISTRATION SYSTEM       ");
            System.out.println("========================================");
            System.out.println("1. Register & Save Vehicles to File");
            System.out.println("2. View All Registered Vehicles from File");
            System.out.println("3. Exit");
            System.out.print("Enter your choice (1-3): ");

            String choiceInput = scanner.nextLine().trim();
            int choice;

            try {
                choice = Integer.parseInt(choiceInput);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number between 1 and 3.");
                continue;
            }

            switch (choice) {
                case 1:
                    registerAndSaveVehicles(scanner);
                    break;
                case 2:
                    readVehiclesFromFile();
                    break;
                case 3:
                    System.out.println("Exiting system. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please choose 1, 2, or 3.");
                    break;
            }
        }

        scanner.close();
    }

    private static void registerAndSaveVehicles(Scanner scanner) {
        System.out.print("\nHow many vehicles do you want to register? ");
        int count;

        try {
            count = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number. Returning to menu.");
            return;
        }

        if (count <= 0) {
            System.out.println("Please enter a number greater than 0.");
            return;
        }

        Vehicle[] newVehicles = new Vehicle[count];

        for (int i = 0; i < count; i++) {
            System.out.println("\n--- Vehicle #" + (i + 1) + " ---");
            int typeChoice = 0;

            while (typeChoice != 1 && typeChoice != 2) {
                System.out.println("Select vehicle type:");
                System.out.println("1. BMW");
                System.out.println("2. Toyota");
                System.out.print("Choice (1 or 2): ");
                try {
                    typeChoice = Integer.parseInt(scanner.nextLine().trim());
                } catch (NumberFormatException e) {
                    typeChoice = 0;
                }
                if (typeChoice != 1 && typeChoice != 2) {
                    System.out.println("Please enter 1 for BMW or 2 for Toyota.");
                }
            }

            System.out.print("Registration Number: ");
            String regNo = scanner.nextLine().trim();

            System.out.print("Owner Name: ");
            String owner = scanner.nextLine().trim();

            int year = readInt(scanner, "Manufacture Year: ");
            double price = readDouble(scanner, "Price: $");

            if (typeChoice == 1) {
                System.out.print("BMW Series (e.g., 3 Series, X5): ");
                String series = scanner.nextLine().trim();
                boolean mSport = readBoolean(scanner, "M Sport Package? (true/false): ");
                newVehicles[i] = new BMW(regNo, owner, year, price, series, mSport);
            } else {
                System.out.print("Toyota Model (e.g., Corolla, RAV4): ");
                String model = scanner.nextLine().trim();
                boolean hybrid = readBoolean(scanner, "Hybrid engine? (true/false): ");
                newVehicles[i] = new Toyota(regNo, owner, year, price, model, hybrid);
            }
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            for (Vehicle v : newVehicles) {
                writer.write(v.toFileString());
                writer.newLine();
            }
            System.out.println("\nSuccessfully saved " + count + " vehicle(s) to " + FILE_NAME + ".");
        } catch (IOException e) {
            System.out.println("Error saving to file: " + e.getMessage());
        }
    }

    private static void readVehiclesFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("\nNo registered vehicles found (" + FILE_NAME + " does not exist yet).");
            return;
        }

        System.out.println("\n========================================");
        System.out.println("      REGISTERED VEHICLES IN FILE       ");
        System.out.println("========================================");

        int index = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                Vehicle vehicle = Vehicle.fromFileString(line);
                if (vehicle != null) {
                    index++;
                    System.out.println("\n[Vehicle " + index + "]");
                    vehicle.displayInfo();
                }
            }

            if (index == 0) {
                System.out.println("File is currently empty.");
            }
        } catch (IOException e) {
            System.out.println("Error reading from file: " + e.getMessage());
        }
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid decimal number.");
            }
        }
    }

    private static boolean readBoolean(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("true") || input.equals("yes") || input.equals("y")) {
                return true;
            }
            if (input.equals("false") || input.equals("no") || input.equals("n")) {
                return false;
            }
            System.out.println("Please enter true or false (or yes/no).");
        }
    }
}