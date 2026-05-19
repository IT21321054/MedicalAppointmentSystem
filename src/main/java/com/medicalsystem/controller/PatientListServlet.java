package com.medicalsystem.controller;

import com.medicalsystem.model.Patient;
import com.medicalsystem.service.PatientService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * This Servlet handles fetching the list of all patients.
 */
@WebServlet("/viewPatients")
public class PatientListServlet extends HttpServlet {

    private PatientService patientService = new PatientService();

    /**
     * Handles HTTP GET requests to display the patient list.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Fetch all patient records from the service layer
        List<Patient> patients = patientService.getAllPatients();

        // 2. Set the patient list as a request attribute to be accessed by the JSP
        request.setAttribute("patientList", patients);

        // 3. Forward the request to viewPatients.jsp to display the data
        request.getRequestDispatcher("viewPatients.jsp").forward(request, response);
    }
}