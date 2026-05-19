package com.medicalsystem.service;

import com.medicalsystem.model.Appointment;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class AppointmentService {

    private static final String FILE_NAME = "appointments.txt";

    private File getStorageFile() {
        return new File(FILE_NAME);
    }

    /**
     * Abstraction: Complex logic hidden from the user interface.
     * Checks if a doctor is already booked for a specific date and time.
     * @return true if the slot is free, false if it is already booked.
     */
    public boolean isTimeSlotAvailable(String doctorId, String date, String time) {
        List<Appointment> allAppointments = getAllAppointments();

        for (Appointment app : allAppointments) {
            // If we find an appointment with the same doctor, date, and time, it's not available
            if (app.getDoctorId().equals(doctorId) &&
                    app.getDate().equals(date) &&
                    app.getTime().equals(time)) {
                return false; // Slot is already taken
            }
        }
        return true; // Slot is free
    }

    /**
     * CREATE: Books a new appointment after checking availability.
     */
    public boolean bookAppointment(Appointment appointment) {
        // Apply Abstraction: Check availability before booking
        if (!isTimeSlotAvailable(appointment.getDoctorId(), appointment.getDate(), appointment.getTime())) {
            System.out.println("Booking failed: Time slot is already taken.");
            return false;
        }

        File file = getStorageFile();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, true))) {
            writer.write(appointment.getFormattedDetails());
            writer.newLine();
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * READ: Fetches all booked appointments from the text file.
     */
    public List<Appointment> getAllAppointments() {
        List<Appointment> appointmentList = new ArrayList<>();
        File file = getStorageFile();

        if (!file.exists()) {
            return appointmentList;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 6) {
                    Appointment app = new Appointment(data[0], data[1], data[2], data[3], data[4], data[5]);
                    appointmentList.add(app);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return appointmentList;
    }
    /**
     * DELETE Operation: Cancels (removes) an appointment from the text file based on its ID.
     * @param appointmentId The unique ID of the appointment to cancel.
     * @return true if canceled successfully, false otherwise.
     */
    public boolean cancelAppointment(String appointmentId) {
        List<Appointment> appointments = getAllAppointments();
        boolean isCancelled = false;

        // Remove the appointment from the list if the ID matches
        isCancelled = appointments.removeIf(app -> app.getAppointmentId().equals(appointmentId));

        if (isCancelled) {
            // Overwrite the file with the updated list
            File file = getStorageFile();
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, false))) {
                for (Appointment app : appointments) {
                    writer.write(app.getFormattedDetails());
                    writer.newLine();
                }
            } catch (IOException e) {
                System.err.println("Error updating appointments file: " + e.getMessage());
                e.printStackTrace();
            }
        }
        return isCancelled;
    }
}