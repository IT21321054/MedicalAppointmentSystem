package com.medicalsystem.model;

/**
 * Inheritance: Admin class inherits from the abstract User class.
 */
public class Admin extends User {

    // Encapsulation: Specific attribute for Admin
    private String adminLevel; // e.g., "Super Admin", "Manager"

    public Admin(String id, String name, String email, String password, String adminLevel) {
        // Call the parent User constructor setting role as "Admin"
        super(id, name, email, password, "Admin");
        this.adminLevel = adminLevel;
    }

    public String getAdminLevel() { return adminLevel; }
    public void setAdminLevel(String adminLevel) { this.adminLevel = adminLevel; }

    /**
     * Polymorphism: Overriding the method to format text for admin records.
     */
    @Override
    public String getFormattedDetails() {
        return getId() + "," + getName() + "," + getEmail() + "," + getPassword() + "," + getAdminLevel();
    }
}