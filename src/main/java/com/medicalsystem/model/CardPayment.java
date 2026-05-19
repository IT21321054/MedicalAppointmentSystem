package com.medicalsystem.model;

/**
 * Inheritance: CardPayment IS-A Payment.
 */
public class CardPayment extends Payment {

    // Encapsulating data specific only to card payments
    private String cardNumber;

    public CardPayment(String paymentId, String appointmentId, double amount, String date, String status, String cardNumber) {
        super(paymentId, appointmentId, amount, date, status);
        this.cardNumber = cardNumber;
    }

    public String getCardNumber() { return cardNumber; }
    public void setCardNumber(String cardNumber) { this.cardNumber = cardNumber; }

    @Override
    public String getPaymentMethod() {
        return "Card";
    }

    // Polymorphism: Overriding to include card details in the text file
    @Override
    public String getFormattedDetails() {
        return getBaseDetails() + ",Card," + cardNumber;
    }
}