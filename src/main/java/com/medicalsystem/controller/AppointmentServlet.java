package com.medicalsystem.controller;

import com.medicalsystem.model.Appointment;
import com.medicalsystem.service.AppointmentService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.UUID;

/**
 * Controller to handle Booking new Appointments.
 * Mapped to the URL "/bookAppointment"
 */
@WebServlet("/bookAppointment")
public class AppointmentServlet extends HttpServlet {

    private AppointmentService appointmentService = new AppointmentService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Retrieve data from the form
        String patientId = request.getParameter("patientId");
        String doctorId = request.getParameter("doctorId");
        String date = request.getParameter("date");
        String time = request.getParameter("time");

        // Generate a unique ID for the appointment (e.g. APP-123e4567...)
        String appointmentId = "APP-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        String status = "Pending"; // Default status

        // 2. Create the Appointment object
        Appointment newAppointment = new Appointment(appointmentId, patientId, doctorId, date, time, status);

        // 3. Try to book the appointment via the Service layer
        boolean isBooked = appointmentService.bookAppointment(newAppointment);

        // 4. Redirect based on success or failure (Failure means slot is taken)
        if (isBooked) {
            response.sendRedirect("bookAppointment.jsp?status=success");
        } else {
            response.sendRedirect("bookAppointment.jsp?status=error");
        }
    }
}