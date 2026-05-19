package com.medicalsystem.controller;

import com.medicalsystem.service.PatientService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/deletePatient")
public class DeletePatientServlet extends HttpServlet {

    private PatientService patientService = new PatientService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Get the ID of the patient to delete from the URL parameter
        String id = request.getParameter("id");

        // 2. Perform the delete operation
        if (id != null) {
            patientService.deletePatient(id);
        }

        // 3. Redirect back to the list page to show updated records
        response.sendRedirect("viewPatients");
    }
}