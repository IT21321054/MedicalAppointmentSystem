package com.medicalsystem.service;

import com.medicalsystem.model.Doctor;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class DoctorService {

    // File to store doctor records
    private static final String FILE_NAME = "doctors.txt";

    private File getStorageFile() {
        return new File(FILE_NAME);
    }

    /**
     * CREATE: Adds a new doctor to the file.
     */
    public boolean registerDoctor(Doctor doctor) {
        File file = getStorageFile();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, true))) {
            writer.write(doctor.getFormattedDetails());
            writer.newLine();
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * READ: Fetches all registered doctors from the text file.
     */
    public List<Doctor> getAllDoctors() {
        List<Doctor> doctorList = new ArrayList<>();
        File file = getStorageFile();

        if (!file.exists()) {
            return doctorList;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Split by comma. We expect 6 attributes for a Doctor.
                String[] data = line.split(",", 6);

                if (data.length == 6) {
                    // Convert the String fee back to a double
                    double fee = Double.parseDouble(data[5]);
                    Doctor doctor = new Doctor(data[0], data[1], data[2], data[3], data[4], fee);
                    doctorList.add(doctor);
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Error reading doctor data: " + e.getMessage());
        }
        return doctorList;
    }
    /**
     * DELETE Operation: Removes a doctor from the text file based on their ID.
     * @param doctorId The unique ID of the doctor to be deleted.
     * @return true if the operation succeeds, false otherwise.
     */
    public boolean deleteDoctor(String doctorId) {
        List<Doctor> doctors = getAllDoctors();
        boolean isDeleted = false;

        // Remove the doctor from the list if the ID matches
        isDeleted = doctors.removeIf(d -> d.getId().equals(doctorId));

        if (isDeleted) {
            // Overwrite the file with the new filtered list
            File file = getStorageFile();
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, false))) {
                for (Doctor d : doctors) {
                    writer.write(d.getFormattedDetails());
                    writer.newLine();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return isDeleted;
    }
}