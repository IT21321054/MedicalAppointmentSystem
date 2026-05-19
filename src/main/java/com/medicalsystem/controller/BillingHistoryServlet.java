package com.medicalsystem.controller;

import com.medicalsystem.model.Payment;
import com.medicalsystem.service.PaymentService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Controller to fetch and display the payment history.
 * Mapped to the URL "/viewBillingHistory"
 */
@WebServlet("/viewBillingHistory")
public class BillingHistoryServlet extends HttpServlet {

    private PaymentService paymentService = new PaymentService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Fetch all processed payments
        List<Payment> payments = paymentService.getAllPayments();

        // Pass the list to the JSP page
        request.setAttribute("paymentList", payments);
        request.getRequestDispatcher("billingHistory.jsp").forward(request, response);
    }
}