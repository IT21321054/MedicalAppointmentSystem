package com.medicalsystem.model;

/**
 * Inheritance: Patient  User (extends)
 */
public class Patient extends User {
    private String phoneNumber;
    private String address;

    public Patient(String id, String name, String email, String password, String phoneNumber, String address) {
        // super()  (User) Constructor
        super(id, name, email, password, "Patient");
        this.phoneNumber = phoneNumber;
        this.address = address;
    }

    // Patient  Getters  Setters
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    /**
     * Polymorphism - Method Overriding.
     * Text File .
     */
    @Override
    public String getFormattedDetails() {
        return getId() + "," + getName() + "," + getEmail() + "," + getPassword() + "," + getPhoneNumber() + "," + getAddress();
    }
}