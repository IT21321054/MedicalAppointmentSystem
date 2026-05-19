package com.medicalsystem.controller;

import com.medicalsystem.model.Payment;
import com.medicalsystem.service.AppointmentService;
import com.medicalsystem.service.DoctorService;
import com.medicalsystem.service.PatientService;
import com.medicalsystem.service.PaymentService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Controller to aggregate data for the Admin Dashboard.
 * Mapped to the URL "/adminDashboard"
 */
@WebServlet("/adminDashboard")
public class AdminDashboardServlet extends HttpServlet {

    private PatientService patientService = new PatientService();
    private DoctorService doctorService = new DoctorService();
    private AppointmentService appointmentService = new AppointmentService();
    private PaymentService paymentService = new PaymentService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Get total counts from all text files
        int totalPatients = patientService.getAllPatients().size();
        int totalDoctors = doctorService.getAllDoctors().size();
        int totalAppointments = appointmentService.getAllAppointments().size();

        // 2. Calculate Total Revenue from the payments file
        List<Payment> payments = paymentService.getAllPayments();
        double totalRevenue = 0.0;
        for (Payment p : payments) {
            totalRevenue += p.getAmount(); // Sum up all payment amounts
        }

        // 3. Set data as request attributes to send to the JSP
        request.setAttribute("totalPatients", totalPatients);
        request.setAttribute("totalDoctors", totalDoctors);
        request.setAttribute("totalAppointments", totalAppointments);
        request.setAttribute("totalRevenue", totalRevenue);

        // 4. Forward to the dashboard view
        request.getRequestDispatcher("adminDashboard.jsp").forward(request, response);
    }
}