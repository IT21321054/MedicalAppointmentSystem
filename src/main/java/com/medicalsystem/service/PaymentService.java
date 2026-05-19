package com.medicalsystem.service;

import com.medicalsystem.model.Payment;
import com.medicalsystem.model.CashPayment;
import com.medicalsystem.model.CardPayment;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class PaymentService {

    private static final String FILE_NAME = "payments.txt";

    private File getStorageFile() {
        return new File(FILE_NAME);
    }

    /**
     * CREATE Operation: Adds a new payment record (Polymorphism allows passing any Payment type).
     */
    public boolean processPayment(Payment payment) {
        File file = getStorageFile();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, true))) {
            writer.write(payment.getFormattedDetails());
            writer.newLine();
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * READ Operation: Fetches all payment records.
     */
    public List<Payment> getAllPayments() {
        List<Payment> paymentList = new ArrayList<>();
        File file = getStorageFile();

        if (!file.exists()) {
            return paymentList;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Expected format: paymentId, appointmentId, amount, date, status, method, cardInfo
                String[] data = line.split(",", 7);
                if (data.length == 7) {
                    double amount = Double.parseDouble(data[2]);
                    String method = data[5];

                    // Re-creating the correct Object type based on the stored payment method
                    if (method.equals("Cash")) {
                        paymentList.add(new CashPayment(data[0], data[1], amount, data[3], data[4]));
                    } else if (method.equals("Card")) {
                        paymentList.add(new CardPayment(data[0], data[1], amount, data[3], data[4], data[6]));
                    }
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Error reading payments: " + e.getMessage());
        }
        return paymentList;
    }
    /**
     * DELETE Operation: Removes a payment record based on the Payment ID.
     * Useful for processing refunds or removing mistakenly added bills.
     */
    public boolean deletePayment(String paymentId) {
        List<Payment> payments = getAllPayments();
        boolean isDeleted = false;

        // Remove the payment if the ID matches
        isDeleted = payments.removeIf(p -> p.getPaymentId().equals(paymentId));

        if (isDeleted) {
            // Overwrite the file with the updated list
            File file = getStorageFile();
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, false))) {
                for (Payment p : payments) {
                    writer.write(p.getFormattedDetails());
                    writer.newLine();
                }
            } catch (IOException e) {
                System.err.println("Error updating payments file: " + e.getMessage());
                e.printStackTrace();
            }
        }
        return isDeleted;
    }
}