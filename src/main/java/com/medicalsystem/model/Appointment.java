package com.medicalsystem.model;

/**
 * Encapsulation: Stores the details of a medical appointment.
 * This class maps the relationship between a Patient and a Doctor.
 */
public class Appointment {

    // Private attributes to protect the data
    private String appointmentId;
    private String patientId;
    private String doctorId;
    private String date;
    private String time;
    private String status; // e.g., "Pending", "Confirmed", "Cancelled"

    // Constructor to initialize an appointment object
    public Appointment(String appointmentId, String patientId, String doctorId, String date, String time, String status) {
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.date = date;
        this.time = time;
        this.status = status;
    }

    // Getters and Setters
    public String getAppointmentId() { return appointmentId; }
    public void setAppointmentId(String appointmentId) { this.appointmentId = appointmentId; }

    public String getPatientId() { return patientId; }
    public void setPatientId(String patientId) { this.patientId = patientId; }

    public String getDoctorId() { return doctorId; }
    public void setDoctorId(String doctorId) { this.doctorId = doctorId; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    /**
     * Prepares the data to be saved in a CSV format inside the text file.
     */
    public String getFormattedDetails() {
        return appointmentId + "," + patientId + "," + doctorId + "," + date + "," + time + "," + status;
    }
}