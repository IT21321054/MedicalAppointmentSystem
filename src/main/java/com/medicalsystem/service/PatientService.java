package com.medicalsystem.service;

import com.medicalsystem.model.Patient;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class PatientService {

    // Explicitly defining the absolute file path is safer for Tomcat deployments.
    // Replace "C:\\Users\\Kanishka\\IdeaProjects\\MedicalAppointmentSystem\\" with your actual project root path if needed,
    // or keep it as a relative path if you are managing the Tomcat working directory properly.
    // For now, we will use a relative path but create a helper method to ensure consistency.
    private static final String FILE_NAME = "patients.txt";

    /**
     * Helper method to get a consistent File object.
     * This helps avoid the issue of Tomcat saving files in a temp directory.
     */
    private File getStorageFile() {
        // Using System.getProperty("user.dir") often points to the Tomcat bin directory.
        // For a university project, placing it directly as "patients.txt" is acceptable,
        // but we print the path to be 100% sure where it is saving.
        File file = new File(FILE_NAME);
        // Uncomment the line below for debugging if you lose the file again
        // System.out.println("Using Database File at: " + file.getAbsolutePath());
        return file;
    }

    /**
     * CREATE Operation: Registers a new patient by appending their data to the file.
     * @param patient The Patient object containing registration details.
     * @return true if the operation is successful, false otherwise.
     */
    public boolean registerPatient(Patient patient) {
        File file = getStorageFile();

        // Use BufferedWriter with FileWriter in 'append' mode (true)
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, true))) {
            writer.write(patient.getFormattedDetails());
            writer.newLine();
            return true;
        } catch (IOException e) {
            System.err.println("Error saving patient data: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * READ Operation: Reads all lines from the text file and converts them into a List of Patient objects.
     * @return A list containing all registered patients.
     */
    public List<Patient> getAllPatients() {
        List<Patient> patientList = new ArrayList<>();
        File file = getStorageFile();

        // Check if the file exists before attempting to read
        if (!file.exists()) {
            return patientList; // Return empty list if no file exists yet
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // FIXED: Use limit '6' in split to handle commas inside the address field
                String[] data = line.split(",", 6);

                // Ensure we have exactly 6 parts before creating the object
                if (data.length == 6) {
                    Patient patient = new Patient(data[0], data[1], data[2], data[3], data[4], data[5]);
                    patientList.add(patient);
                } else {
                    System.err.println("Skipped corrupted data line: " + line);
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading patient data: " + e.getMessage());
            e.printStackTrace();
        }
        return patientList;
    }

    /**
     * READ (Single) Operation: Fetches a specific patient by ID (Useful for the Update process).
     * @param id The Patient ID to search for.
     * @return The Patient object if found, otherwise null.
     */
    public Patient getPatientById(String id) {
        List<Patient> allPatients = getAllPatients();
        for (Patient p : allPatients) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        return null;
    }

    /**
     * UPDATE Operation: Modifies an existing patient's data.
     * @param updatedPatient The Patient object with new details.
     * @return true if successful, false if the patient was not found.
     */
    public boolean updatePatient(Patient updatedPatient) {
        List<Patient> patients = getAllPatients();
        boolean isUpdated = false;

        // Iterate and replace the target patient
        for (int i = 0; i < patients.size(); i++) {
            if (patients.get(i).getId().equals(updatedPatient.getId())) {
                patients.set(i, updatedPatient); // Replace old object with new one
                isUpdated = true;
                break;
            }
        }

        if (isUpdated) {
            // Overwrite the file with the updated list
            saveAllPatients(patients);
        }
        return isUpdated;
    }

    /**
     * DELETE Operation: Removes a patient from the text file based on their ID.
     * @param patientId The unique ID of the patient to be deleted.
     * @return true if the operation succeeds, false otherwise.
     */
    public boolean deletePatient(String patientId) {
        List<Patient> patients = getAllPatients();
        boolean isDeleted = false;

        // Remove the patient from the list if the ID matches (Using Java 8 lambda)
        isDeleted = patients.removeIf(p -> p.getId().equals(patientId));

        if (isDeleted) {
            // Overwrite the file with the new filtered list
            saveAllPatients(patients);
        }
        return isDeleted;
    }

    /**
     * Helper Method: Overwrites the entire file with a given list of patients.
     * Used by both Update and Delete operations.
     */
    private void saveAllPatients(List<Patient> patients) {
        File file = getStorageFile();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, false))) { // false = overwrite mode
            for (Patient p : patients) {
                writer.write(p.getFormattedDetails());
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error updating file: " + e.getMessage());
            e.printStackTrace();
        }
    }
}