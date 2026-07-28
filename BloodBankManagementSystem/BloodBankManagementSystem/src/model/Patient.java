package model;

/**
 * Patient.java
 * ------------
 * Represents a single patient who is registered in the system
 * (typically because they need blood).
 * This is a plain model class - only data + getters/setters.
 */
public class Patient {

    // ---------- Fields ----------
    private int patientId;
    private String name;
    private int age;
    private String bloodGroupRequired;
    private String hospitalName;
    private String contactNumber;

    // ---------- Constructor ----------
    public Patient(int patientId, String name, int age, String bloodGroupRequired,
                   String hospitalName, String contactNumber) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.bloodGroupRequired = bloodGroupRequired;
        this.hospitalName = hospitalName;
        this.contactNumber = contactNumber;
    }

    // ---------- Getters and Setters ----------

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getBloodGroupRequired() {
        return bloodGroupRequired;
    }

    public void setBloodGroupRequired(String bloodGroupRequired) {
        this.bloodGroupRequired = bloodGroupRequired;
    }

    public String getHospitalName() {
        return hospitalName;
    }

    public void setHospitalName(String hospitalName) {
        this.hospitalName = hospitalName;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    /**
     * Returns a neatly formatted, human-readable representation of this patient.
     */
    @Override
    public String toString() {
        return "Patient ID          : " + patientId + "\n"
                + "Name                : " + name + "\n"
                + "Age                 : " + age + "\n"
                + "Blood Group Needed  : " + bloodGroupRequired + "\n"
                + "Hospital Name       : " + hospitalName + "\n"
                + "Contact Number      : " + contactNumber;
    }
}
