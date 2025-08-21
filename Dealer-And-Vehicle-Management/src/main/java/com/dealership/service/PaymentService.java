package com.dealership.service;

import java.util.List;
import com.dealership.entity.Payment;

public interface PaymentService {

    // Create payment (initially PENDING)
    Payment initiatePayment(Long dealerId, Double amount, String method);

    // Fetch by ID
    Payment getPaymentById(Long id);

    // Fetch all payments
    List<Payment> getAllPayments();

    // Helper method: simulate async payment callback
    void simulatePaymentCallback(Long paymentId);
}
