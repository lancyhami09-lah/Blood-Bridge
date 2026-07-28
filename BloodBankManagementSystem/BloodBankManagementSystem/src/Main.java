import model.Donor;
import model.Patient;
import service.BloodBankService;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 * Main.java
 * ---------
 * Entry point of the Blood Bank Management System (console version).
 *
 * This class is ONLY responsible for:
 *   - showing the menu
 *   - reading user input (via Scanner)
 *   - calling the appropriate method on BloodBankService
 *   - printing the result back to the console
 *
 * All the actual logic (storing donors, checking stock, etc.) lives in
 * service.BloodBankService, which keeps this class simple and readable.
 */
public class Main {

    // Single Scanner shared across the whole program (reading System.in).
    private static Scanner scanner = new Scanner(System.in);

    // The service object that holds all our data and business logic.
    private static BloodBankService service = new BloodBankService();

    // The 8 valid blood groups, used for validation and reference.
    private static final String[] VALID_BLOOD_GROUPS =
            {"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"};

    public static void main(String[] args) {

        boolean running = true;

        // ---------- Main program loop ----------
        // Keeps showing the menu until the user chooses to exit (option 11).
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addDonor();
                    break;
                case 2:
                    viewDonors();
                    break;
                case 3:
                    searchDonorByBloodGroup();
                    break;
                case 4:
                    addBloodStock();
                    break;
                case 5:
                    viewBloodStock();
                    break;
                case 6:
                    requestBlood();
                    break;
                case 7:
                    registerPatient();
                    break;
                case 8:
                    viewPatients();
                    break;
                case 9:
                    updateDonor();
                    break;
                case 10:
                    deleteDonor();
                    break;
                case 11:
                    running = false;
                    System.out.println("\nThank you for using the Blood Bank Management System. Goodbye!");
                    break;
                default:
                    System.out.println("\nInvalid choice! Please enter a number between 1 and 11.");
            }
        }

        scanner.close();
    }

    /**
     * Prints the main menu to the console.
     */
    private static void printMenu() {
        System.out.println("\n===== BLOOD BANK MANAGEMENT SYSTEM =====");
        System.out.println("1. Add Donor");
        System.out.println("2. View Donors");
        System.out.println("3. Search Donor by Blood Group");
        System.out.println("4. Add Blood Stock");
        System.out.println("5. View Blood Stock");
        System.out.println("6. Request Blood");
        System.out.println("7. Register Patient");
        System.out.println("8. View Patients");
        System.out.println("9. Update Donor Details");
        System.out.println("10. Delete Donor");
        System.out.println("11. Exit");
        System.out.println("=========================================");
    }

    // =====================================================================
    // ---------------------------- DONOR FEATURES --------------------------
    // =====================================================================

    /**
     * Option 1: Collects donor details from the user and adds a new donor.
     */
    private static void addDonor() {
        System.out.println("\n--- Add Donor ---");

        int donorId = readInt("Enter Donor ID: ");
        if (service.donorIdExists(donorId)) {
            System.out.println("A donor with this ID already exists! Please use a different ID.");
            return;
        }

        String name = readNonEmptyString("Enter Name: ");
        int age = readPositiveInt("Enter Age: ");
        String gender = readNonEmptyString("Enter Gender: ");
        String phoneNumber = readNonEmptyString("Enter Phone Number: ");
        String bloodGroup = readValidBloodGroup("Enter Blood Group (A+, A-, B+, B-, AB+, AB-, O+, O-): ");
        String address = readNonEmptyString("Enter Address: ");

        Donor donor = new Donor(donorId, name, age, gender, phoneNumber, bloodGroup, address);
        service.addDonor(donor);

        System.out.println("\nDonor added successfully!");
    }

    /**
     * Option 2: Displays all registered donors.
     */
    private static void viewDonors() {
        System.out.println("\n--- All Donors ---");
        List<Donor> donors = service.getAllDonors();

        if (donors.isEmpty()) {
            System.out.println("No donors registered yet.");
            return;
        }

        for (Donor donor : donors) {
            System.out.println("-----------------------------");
            System.out.println(donor);
        }
        System.out.println("-----------------------------");
        System.out.println("Total Donors: " + donors.size());
    }

    /**
     * Option 3: Searches and displays donors matching a given blood group.
     */
    private static void searchDonorByBloodGroup() {
        System.out.println("\n--- Search Donor by Blood Group ---");
        String bloodGroup = readValidBloodGroup("Enter Blood Group to search (A+, A-, B+, B-, AB+, AB-, O+, O-): ");

        List<Donor> matches = service.searchDonorsByBloodGroup(bloodGroup);

        if (matches.isEmpty()) {
            System.out.println("No donors found with blood group " + bloodGroup + ".");
            return;
        }

        System.out.println("Donors with blood group " + bloodGroup + ":");
        for (Donor donor : matches) {
            System.out.println("-----------------------------");
            System.out.println(donor);
        }
        System.out.println("-----------------------------");
        System.out.println("Total matches: " + matches.size());
    }

    /**
     * Option 9: Updates the details of an existing donor.
     * The user picks which fields to update; leaving blank keeps the old value.
     */
    private static void updateDonor() {
        System.out.println("\n--- Update Donor Details ---");
        int donorId = readInt("Enter Donor ID to update: ");

        Donor donor = service.findDonorById(donorId);
        if (donor == null) {
            System.out.println("No donor found with ID " + donorId + ".");
            return;
        }

        System.out.println("Current details:");
        System.out.println(donor);
        System.out.println("\nEnter new details below. Press ENTER to keep the current value.");

        System.out.print("New Name [" + donor.getName() + "]: ");
        String name = scanner.nextLine();
        if (!name.trim().isEmpty()) {
            donor.setName(name.trim());
        }

        System.out.print("New Age [" + donor.getAge() + "]: ");
        String ageInput = scanner.nextLine();
        if (!ageInput.trim().isEmpty()) {
            try {
                int age = Integer.parseInt(ageInput.trim());
                if (age > 0) {
                    donor.setAge(age);
                } else {
                    System.out.println("Age must be positive - keeping old value.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid age entered - keeping old value.");
            }
        }

        System.out.print("New Gender [" + donor.getGender() + "]: ");
        String gender = scanner.nextLine();
        if (!gender.trim().isEmpty()) {
            donor.setGender(gender.trim());
        }

        System.out.print("New Phone Number [" + donor.getPhoneNumber() + "]: ");
        String phone = scanner.nextLine();
        if (!phone.trim().isEmpty()) {
            donor.setPhoneNumber(phone.trim());
        }

        System.out.print("New Blood Group [" + donor.getBloodGroup() + "]: ");
        String bloodGroup = scanner.nextLine();
        if (!bloodGroup.trim().isEmpty()) {
            String normalized = bloodGroup.trim().toUpperCase();
            if (service.isValidBloodGroup(normalized)) {
                donor.setBloodGroup(normalized);
            } else {
                System.out.println("Invalid blood group entered - keeping old value.");
            }
        }

        System.out.print("New Address [" + donor.getAddress() + "]: ");
        String address = scanner.nextLine();
        if (!address.trim().isEmpty()) {
            donor.setAddress(address.trim());
        }

        System.out.println("\nDonor details updated successfully!");
        System.out.println(donor);
    }

    /**
     * Option 10: Deletes a donor by ID.
     */
    private static void deleteDonor() {
        System.out.println("\n--- Delete Donor ---");
        int donorId = readInt("Enter Donor ID to delete: ");

        boolean deleted = service.deleteDonor(donorId);
        if (deleted) {
            System.out.println("Donor with ID " + donorId + " deleted successfully.");
        } else {
            System.out.println("No donor found with ID " + donorId + ".");
        }
    }

    // =====================================================================
    // --------------------------- PATIENT FEATURES --------------------------
    // =====================================================================

    /**
     * Option 7: Collects patient details and registers a new patient.
     */
    private static void registerPatient() {
        System.out.println("\n--- Register Patient ---");

        int patientId = readInt("Enter Patient ID: ");
        if (service.patientIdExists(patientId)) {
            System.out.println("A patient with this ID already exists! Please use a different ID.");
            return;
        }

        String name = readNonEmptyString("Enter Name: ");
        int age = readPositiveInt("Enter Age: ");
        String bloodGroup = readValidBloodGroup("Enter Blood Group Required (A+, A-, B+, B-, AB+, AB-, O+, O-): ");
        String hospitalName = readNonEmptyString("Enter Hospital Name: ");
        String contactNumber = readNonEmptyString("Enter Contact Number: ");

        Patient patient = new Patient(patientId, name, age, bloodGroup, hospitalName, contactNumber);
        service.registerPatient(patient);

        System.out.println("\nPatient registered successfully!");
    }

    /**
     * Option 8: Displays all registered patients.
     */
    private static void viewPatients() {
        System.out.println("\n--- All Patients ---");
        List<Patient> patients = service.getAllPatients();

        if (patients.isEmpty()) {
            System.out.println("No patients registered yet.");
            return;
        }

        for (Patient patient : patients) {
            System.out.println("-----------------------------");
            System.out.println(patient);
        }
        System.out.println("-----------------------------");
        System.out.println("Total Patients: " + patients.size());
    }

    // =====================================================================
    // ------------------------- BLOOD STOCK FEATURES -------------------------
    // =====================================================================

    /**
     * Option 4: Adds units to the blood stock for a chosen blood group.
     */
    private static void addBloodStock() {
        System.out.println("\n--- Add Blood Stock ---");
        String bloodGroup = readValidBloodGroup("Enter Blood Group (A+, A-, B+, B-, AB+, AB-, O+, O-): ");
        int units = readPositiveInt("Enter Units to Add: ");

        service.addBloodStock(bloodGroup, units);
        System.out.println(units + " unit(s) of " + bloodGroup + " added to stock successfully.");
    }

    /**
     * Option 5: Displays the current blood stock for every blood group.
     */
    private static void viewBloodStock() {
        System.out.println("\n--- Current Blood Stock ---");
        Map<String, Integer> stock = service.getBloodStock();

        System.out.printf("%-12s %-10s%n", "Blood Group", "Units");
        System.out.println("-----------------------");
        for (Map.Entry<String, Integer> entry : stock.entrySet()) {
            System.out.printf("%-12s %-10d%n", entry.getKey(), entry.getValue());
        }
    }

    // =====================================================================
    // -------------------------- BLOOD REQUEST FEATURE ------------------------
    // =====================================================================

    /**
     * Option 6: Handles a blood request - checks availability and reduces
     * stock if enough units are available, otherwise informs the user.
     */
    private static void requestBlood() {
        System.out.println("\n--- Request Blood ---");
        String bloodGroup = readValidBloodGroup("Enter Blood Group needed (A+, A-, B+, B-, AB+, AB-, O+, O-): ");
        int units = readPositiveInt("Enter Units Required: ");

        boolean approved = service.requestBlood(bloodGroup, units);

        if (approved) {
            System.out.println("\nRequest APPROVED! " + units + " unit(s) of " + bloodGroup
                    + " have been issued and stock has been updated.");
        } else {
            System.out.println("\nBlood Not Available! Not enough stock of " + bloodGroup + " to fulfill this request.");
        }
    }

    // =====================================================================
    // --------------------------- INPUT HELPER METHODS -----------------------
    // =====================================================================
    // These helper methods handle invalid input gracefully - if the user
    // types something unexpected, the program asks again instead of crashing.

    /**
     * Reads an integer from the console, re-prompting until valid input is given.
     */
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            try {
                return Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a whole number.");
            }
        }
    }

    /**
     * Reads a positive integer (greater than 0), re-prompting until valid.
     */
    private static int readPositiveInt(String prompt) {
        while (true) {
            int value = readInt(prompt);
            if (value > 0) {
                return value;
            }
            System.out.println("Please enter a number greater than 0.");
        }
    }

    /**
     * Reads a non-empty String from the console, re-prompting if left blank.
     */
    private static String readNonEmptyString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            if (!input.trim().isEmpty()) {
                return input.trim();
            }
            System.out.println("This field cannot be empty. Please try again.");
        }
    }

    /**
     * Reads a blood group from the console and validates it against the
     * 8 recognized blood groups (case-insensitive), re-prompting if invalid.
     */
    private static String readValidBloodGroup(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim().toUpperCase();

            for (String validGroup : VALID_BLOOD_GROUPS) {
                if (validGroup.equals(input)) {
                    return input;
                }
            }
            System.out.println("Invalid blood group! Valid options are: A+, A-, B+, B-, AB+, AB-, O+, O-");
        }
    }
}
