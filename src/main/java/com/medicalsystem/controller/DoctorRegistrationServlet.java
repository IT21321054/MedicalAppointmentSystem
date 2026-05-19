package com.medicalsystem.controller;

import com.medicalsystem.model.Doctor;
import com.medicalsystem.service.DoctorService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Controller to handle Doctor Registration.
 * Mapped to the URL "/registerDoctor"
 */
@WebServlet("/registerDoctor")
public class DoctorRegistrationServlet extends HttpServlet {

    private DoctorService doctorService = new DoctorService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Retrieve data from the registration form
        String id = request.getParameter("doctorId");
        String name = request.getParameter("fullName");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String specialization = request.getParameter("specialization");

        // Convert the fee from String to double
        double fee = 0.0;
        try {
            fee = Double.parseDouble(request.getParameter("fee"));
        } catch (NumberFormatException e) {
            System.err.println("Invalid fee format entered.");
        }

        // 2. Apply OOP concepts: Create a new Doctor object
        Doctor newDoctor = new Doctor(id, name, email, password, specialization, fee);

        // 3. Save the doctor details using the Service layer
        boolean isSaved = doctorService.registerDoctor(newDoctor);

        // 4. Redirect based on the result
        if (isSaved) {
            response.sendRedirect("addDoctor.jsp?status=success");
        } else {
            response.sendRedirect("addDoctor.jsp?status=error");
        }
    }
}