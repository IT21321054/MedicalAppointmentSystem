package com.medicalsystem.model;

/**
 * Inheritance: Doctor class inherits from the abstract User class.
 * This demonstrates the "IS-A" relationship (A Doctor IS A User).
 */
public class Doctor extends User {

    // Encapsulation: Private fields specific to a Doctor
    private String specialization;
    private double consultationFee;

    /**
     * Constructor for Doctor class.
     * Uses super() to pass common attributes to the parent User class.
     */
    public Doctor(String id, String name, String email, String password, String specialization, double consultationFee) {
        super(id, name, email, password, "Doctor"); // "Doctor" is hardcoded as the role
        this.specialization = specialization;
        this.consultationFee = consultationFee;
    }

    // Getters and Setters
    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(double consultationFee) {
        this.consultationFee = consultationFee;
    }

    /**
     * Polymorphism (Method Overriding):
     * Providing a specific implementation for formatting Doctor details to be saved in a text file.
     */
    @Override
    public String getFormattedDetails() {
        // Format: ID,Name,Email,Password,Specialization,Fee
        return getId() + "," + getName() + "," + getEmail() + "," +
                getPassword() + "," + getSpecialization() + "," + getConsultationFee();
    }
}