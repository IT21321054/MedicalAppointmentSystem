package com.medicalsystem.controller;

import com.medicalsystem.service.PaymentService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Controller to handle the deletion (refund) of a payment.
 * Mapped to the URL "/deletePayment"
 */
@WebServlet("/deletePayment")
public class DeletePaymentServlet extends HttpServlet {

    private PaymentService paymentService = new PaymentService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Get the payment ID from the URL parameter
        String id = request.getParameter("id");

        // Delete the payment record
        if (id != null && !id.isEmpty()) {
            paymentService.deletePayment(id);
        }

        // Redirect back to the billing history page
        response.sendRedirect("viewBillingHistory");
    }
}