package model;

/**
 * Donor.java
 * ----------
 * Represents a single blood donor.
 * This is a plain model class (OOP) - it only stores data about
 * a donor and provides getters/setters to access/modify it.
 */
public class Donor {

    // ---------- Fields ----------
    private int donorId;
    private String name;
    private int age;
    private String gender;
    private String phoneNumber;
    private String bloodGroup;
    private String address;

    // ---------- Constructor ----------
    public Donor(int donorId, String name, int age, String gender,
                 String phoneNumber, String bloodGroup, String address) {
        this.donorId = donorId;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.phoneNumber = phoneNumber;
        this.bloodGroup = bloodGroup;
        this.address = address;
    }

    // ---------- Getters and Setters ----------

    public int getDonorId() {
        return donorId;
    }

    public void setDonorId(int donorId) {
        this.donorId = donorId;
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

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Returns a neatly formatted, human-readable representation of this donor.
     * Used whenever we need to print donor details to the console.
     */
    @Override
    public String toString() {
        return "Donor ID     : " + donorId + "\n"
                + "Name         : " + name + "\n"
                + "Age          : " + age + "\n"
                + "Gender       : " + gender + "\n"
                + "Phone Number : " + phoneNumber + "\n"
                + "Blood Group  : " + bloodGroup + "\n"
                + "Address      : " + address;
    }
}
