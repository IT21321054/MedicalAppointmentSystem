package com.medicalsystem.controller;

import com.medicalsystem.service.DoctorService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/deleteDoctor")
public class DeleteDoctorServlet extends HttpServlet {

    private DoctorService doctorService = new DoctorService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Get the ID of the doctor to delete from the URL
        String id = request.getParameter("id");

        // 2. Perform the delete operation
        if (id != null && !id.isEmpty()) {
            doctorService.deleteDoctor(id);
        }

        // 3. Redirect back to the list page
        response.sendRedirect("viewDoctors");
    }
}