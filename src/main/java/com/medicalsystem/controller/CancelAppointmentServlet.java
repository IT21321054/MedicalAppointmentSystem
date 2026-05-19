package com.medicalsystem.controller;

import com.medicalsystem.service.AppointmentService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Controller to handle the cancellation (deletion) of an appointment.
 * Mapped to the URL "/cancelAppointment"
 */
@WebServlet("/cancelAppointment")
public class CancelAppointmentServlet extends HttpServlet {

    private AppointmentService appointmentService = new AppointmentService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Get the appointment ID from the URL parameter
        String id = request.getParameter("id");

        // Cancel the appointment
        if (id != null && !id.isEmpty()) {
            appointmentService.cancelAppointment(id);
        }

        // Redirect back to the view page to see the updated list
        response.sendRedirect("viewAppointments");
    }
}