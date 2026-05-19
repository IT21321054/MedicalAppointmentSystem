package com.medicalsystem.controller;

import com.medicalsystem.model.Doctor;
import com.medicalsystem.service.DoctorService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Controller to handle fetching and displaying the list of doctors.
 * Mapped to the URL "/viewDoctors"
 */
@WebServlet("/viewDoctors")
public class DoctorListServlet extends HttpServlet {

    private DoctorService doctorService = new DoctorService();

    /**
     * Handles HTTP GET requests to retrieve doctor data.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Fetch all doctor records from the text file via the Service layer
        List<Doctor> doctors = doctorService.getAllDoctors();

        // 2. Attach the list to the request object so the JSP can access it
        request.setAttribute("doctorList", doctors);

        // 3. Forward the request and response to the viewDoctors.jsp page
        request.getRequestDispatcher("viewDoctors.jsp").forward(request, response);
    }
}