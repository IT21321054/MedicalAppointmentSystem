package com.medicalsystem.controller;

import com.medicalsystem.model.Patient;
import com.medicalsystem.service.PatientService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * The @WebServlet annotation maps this Servlet to a specific URL.
 * When the user submits the form to "/registerPatient", this class handles it.
 */
@WebServlet("/registerPatient")
public class PatientRegistrationServlet extends HttpServlet {

    private PatientService patientService = new PatientService();

    /**
     * Handles HTTP POST requests (sent when a form is submitted).
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Retrieve data from the HTML form using the 'name' attributes
        String id = request.getParameter("patientId");
        String name = request.getParameter("fullName");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");

        // 2. Create a new Patient object (Applying OOP)
        Patient newPatient = new Patient(id, name, email, password, phone, address);

        // 3. Call the service layer to save the data to the text file
        boolean isSaved = patientService.registerPatient(newPatient);

        // 4. Redirect the user based on the result
        if (isSaved) {
            // If successful, go back to the registration page with a success message
            // In a real app, you might redirect to a 'Success' page or 'Patient List'
            response.sendRedirect("register.jsp?status=success");
        } else {
            // If it fails, go back with an error message
            response.sendRedirect("register.jsp?status=error");
        }
    }
}