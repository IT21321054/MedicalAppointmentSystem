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
 * Controller to handle the Updating of Patient records.
 * Mapped to "/updatePatientServlet"
 */
@WebServlet("/updatePatientServlet")
public class UpdatePatientServlet extends HttpServlet {

    private PatientService patientService = new PatientService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Retrieve the updated data from the form
        String id = request.getParameter("patientId"); // Hidden field
        String name = request.getParameter("fullName");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");

        // 2. Create a new Patient object with the updated details
        Patient updatedPatient = new Patient(id, name, email, password, phone, address);

        // 3. Call the service layer to update the text file
        boolean isUpdated = patientService.updatePatient(updatedPatient);

        // 4. Redirect back to the patient list view
        if (isUpdated) {
            // Adding a small URL parameter to show success message (optional, but good practice)
            response.sendRedirect("viewPatients?update=success");
        } else {
            response.sendRedirect("viewPatients?update=error");
        }
    }
}