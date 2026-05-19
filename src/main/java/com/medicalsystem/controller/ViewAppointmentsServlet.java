package com.medicalsystem.controller;

import com.medicalsystem.model.Appointment;
import com.medicalsystem.service.AppointmentService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Controller to fetch and display all booked appointments.
 * Mapped to the URL "/viewAppointments"
 */
@WebServlet("/viewAppointments")
public class ViewAppointmentsServlet extends HttpServlet {

    private AppointmentService appointmentService = new AppointmentService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Fetch all appointments
        List<Appointment> appointments = appointmentService.getAllAppointments();

        // Pass the list to the JSP page
        request.setAttribute("appointmentList", appointments);
        request.getRequestDispatcher("viewAppointments.jsp").forward(request, response);
    }
}