package service;

import model.BloodBank;
import model.Donor;
import model.Patient;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * BloodBankService.java
 * ----------------------
 * This is the "service" layer of the application - it contains all the
 * business logic (adding donors, searching, managing stock, handling
 * blood requests, etc.) and keeps the data in memory using ArrayLists.
 *
 * Main.java (the console/menu layer) calls methods on this class instead
 * of manipulating the ArrayLists directly. This keeps the menu code
 * clean and separates "what the program does" (here) from
 * "how the user interacts with it" (Main.java).
 *
 * NOTE: Since this project stores data only in memory (ArrayList), all
 * data is lost when the program is closed - there is no database or file
 * storage involved, as requested.
 */
public class BloodBankService {

    // In-memory storage for donors and patients.
    private List<Donor> donorList;
    private List<Patient> patientList;

    // Manages the blood unit inventory (one BloodBank object for the whole system).
    private BloodBank bloodBank;

    /**
     * Constructor - initializes empty donor/patient lists and a fresh,
     * empty blood stock (all 8 blood groups start at 0 units).
     */
    public BloodBankService() {
        donorList = new ArrayList<>();
        patientList = new ArrayList<>();
        bloodBank = new BloodBank();
    }

    // =====================================================================
    // ---------------------------- DONOR METHODS -------------------------
    // =====================================================================

    /**
     * Checks whether a donor with the given ID already exists.
     * Used to prevent duplicate Donor IDs.
     */
    public boolean donorIdExists(int donorId) {
        return findDonorById(donorId) != null;
    }

    /**
     * Adds a new donor to the system.
     *
     * @param donor the Donor object to add
     */
    public void addDonor(Donor donor) {
        donorList.add(donor);
    }

    /**
     * Returns the full list of donors currently registered.
     */
    public List<Donor> getAllDonors() {
        return donorList;
    }

    /**
     * Searches for all donors that match a given blood group exactly.
     *
     * @param bloodGroup the blood group to search for (already normalized, e.g. "O+")
     * @return a List of matching donors (empty list if none found)
     */
    public List<Donor> searchDonorsByBloodGroup(String bloodGroup) {
        List<Donor> matches = new ArrayList<>();
        for (Donor donor : donorList) {
            if (donor.getBloodGroup().equalsIgnoreCase(bloodGroup)) {
                matches.add(donor);
            }
        }
        return matches;
    }

    /**
     * Finds a donor by their donor ID.
     *
     * @param donorId the ID to search for
     * @return the matching Donor object, or null if not found
     */
    public Donor findDonorById(int donorId) {
        for (Donor donor : donorList) {
            if (donor.getDonorId() == donorId) {
                return donor;
            }
        }
        return null;
    }

    /**
     * Deletes a donor by their donor ID.
     *
     * @param donorId the ID of the donor to remove
     * @return true if a donor was found and removed, false otherwise
     */
    public boolean deleteDonor(int donorId) {
        Donor donor = findDonorById(donorId);
        if (donor != null) {
            donorList.remove(donor);
            return true;
        }
        return false;
    }

    // =====================================================================
    // --------------------------- PATIENT METHODS ------------------------
    // =====================================================================

    /**
     * Checks whether a patient with the given ID already exists.
     */
    public boolean patientIdExists(int patientId) {
        return findPatientById(patientId) != null;
    }

    /**
     * Registers a new patient in the system.
     */
    public void registerPatient(Patient patient) {
        patientList.add(patient);
    }

    /**
     * Returns the full list of registered patients.
     */
    public List<Patient> getAllPatients() {
        return patientList;
    }

    /**
     * Finds a patient by their patient ID.
     *
     * @param patientId the ID to search for
     * @return the matching Patient object, or null if not found
     */
    public Patient findPatientById(int patientId) {
        for (Patient patient : patientList) {
            if (patient.getPatientId() == patientId) {
                return patient;
            }
        }
        return null;
    }

    // =====================================================================
    // ------------------------- BLOOD STOCK METHODS -----------------------
    // =====================================================================

    /**
     * Checks whether the given String is a valid, recognized blood group.
     */
    public boolean isValidBloodGroup(String bloodGroup) {
        return bloodBank.isValidBloodGroup(bloodGroup);
    }

    /**
     * Adds units of a blood group to the stock (e.g. after a successful donation).
     */
    public void addBloodStock(String bloodGroup, int units) {
        bloodBank.addUnits(bloodGroup, units);
    }

    /**
     * Returns the current stock map (blood group -> units available),
     * so it can be printed to the console by Main.java.
     */
    public Map<String, Integer> getBloodStock() {
        return bloodBank.getStock();
    }

    // =====================================================================
    // -------------------------- BLOOD REQUEST METHOD ----------------------
    // =====================================================================

    /**
     * Handles a blood request: checks whether enough stock is available for
     * the requested blood group, and if so, reduces the stock accordingly.
     *
     * @param bloodGroup    the blood group requested
     * @param unitsRequired how many units are needed
     * @return true if the request was approved (stock was sufficient and
     *         has now been reduced), false if there was not enough stock
     */
    public boolean requestBlood(String bloodGroup, int unitsRequired) {
        return bloodBank.reduceUnits(bloodGroup, unitsRequired);
    }
}
