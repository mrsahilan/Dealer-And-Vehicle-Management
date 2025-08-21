package com.dealership.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dealership.entity.Payment;
import com.dealership.exception.PaymentNotFoundException;
import com.dealership.repository.PaymentRepository;
import com.dealership.service.PaymentService;

@Service
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentServiceImpl(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    @Override
    @Transactional
    public Payment initiatePayment(Long dealerId, Double amount, String method) {
        Payment payment = new Payment();
        payment.setDealerId(dealerId);
        payment.setAmount(amount);
        payment.setMethod(method);
        payment.setCreatedAt(LocalDateTime.now());
        payment.setStatus("PENDING");

        Payment savedPayment = paymentRepository.save(payment);

        // Trigger async callback
        simulatePaymentCallback(savedPayment.getId());

        return savedPayment;
    }

    @Override
    public Payment getPaymentById(Long id) {
        return paymentRepository.findById(id)
                .orElseThrow(() -> new PaymentNotFoundException("Payment not found with ID: " + id));
    }

    @Override
    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    @Override
    @Async
    public void simulatePaymentCallback(Long paymentId) {
        try {
            Thread.sleep(5000); // Simulate 5-second delay
            Payment payment = paymentRepository.findById(paymentId).orElse(null);
            if (payment != null) {
                payment.setStatus("SUCCESS");
                paymentRepository.save(payment);
                System.out.println("Payment ID " + paymentId + " updated to SUCCESS");
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
