package com.medicalsystem.controller;

import com.medicalsystem.model.CardPayment;
import com.medicalsystem.model.CashPayment;
import com.medicalsystem.model.Payment;
import com.medicalsystem.service.PaymentService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

/**
 * Controller to process both Cash and Card payments.
 * Mapped to "/processPayment"
 */
@WebServlet("/processPayment")
public class ProcessPaymentServlet extends HttpServlet {

    private PaymentService paymentService = new PaymentService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String appointmentId = request.getParameter("appointmentId");
        String paymentMethod = request.getParameter("paymentMethod");
        double amount = 0.0;

        try {
            amount = Double.parseDouble(request.getParameter("amount"));
        } catch (NumberFormatException e) {
            System.err.println("Invalid amount format.");
        }

        // Generate unique payment ID and today's date
        String paymentId = "PAY-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        String date = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
        String status = "Paid";

        Payment newPayment = null;

        // Apply Polymorphism: Create the specific subclass based on user selection
        if ("Cash".equals(paymentMethod)) {
            newPayment = new CashPayment(paymentId, appointmentId, amount, date, status);
        } else if ("Card".equals(paymentMethod)) {
            String cardNumber = request.getParameter("cardNumber");
            newPayment = new CardPayment(paymentId, appointmentId, amount, date, status, cardNumber);
        }

        if (newPayment != null) {
            boolean isProcessed = paymentService.processPayment(newPayment);
            if (isProcessed) {
                response.sendRedirect("checkout.jsp?status=success&payId=" + paymentId);
                return;
            }
        }
        response.sendRedirect("checkout.jsp?status=error");
    }
}