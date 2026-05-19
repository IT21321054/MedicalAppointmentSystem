package com.medicalsystem.model;

/**
 * Inheritance: CashPayment IS-A Payment.
 */
public class CashPayment extends Payment {

    public CashPayment(String paymentId, String appointmentId, double amount, String date, String status) {
        super(paymentId, appointmentId, amount, date, status);
    }

    @Override
    public String getPaymentMethod() {
        return "Cash";
    }

    // Polymorphism: Overriding the method to format text for file storage
    @Override
    public String getFormattedDetails() {
        // Appending payment method and "None" for card details
        return getBaseDetails() + ",Cash,None";
    }
}