package com.dealership.controller;

import com.dealership.entity.Payment;
import com.dealership.exception.InvalidPaymentDetailsException;
import com.dealership.payload.ResponseMessage;
import com.dealership.service.PaymentService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
@Tag(name = "Payment Management", description = "APIs for handling dealer subscription payments")
public class PaymentController {

	private final PaymentService paymentService;

	public PaymentController(PaymentService paymentService) {
		this.paymentService = paymentService;
	}

	// ================= INITIATE PAYMENT =================
	@PostMapping("/initiate")
	@Operation(summary = "Initiate payment", description = "Creates a payment record and simulates delayed SUCCESS update")
	public ResponseEntity<ResponseMessage<Payment>> initiatePayment(@RequestParam Long dealerId,
			@RequestParam Double amount, @RequestParam String method) {

		if (amount <= 0) {
			throw new InvalidPaymentDetailsException("Payment amount must be greater than 0!");
		}

		Payment payment = paymentService.initiatePayment(dealerId, amount, method);

		return new ResponseEntity<>(
				new ResponseMessage<>(HttpStatus.CREATED, "Payment initiated successfully! Status: PENDING", payment),
				HttpStatus.CREATED);
	}

	// ================= GET PAYMENT BY ID =================
	@GetMapping("/{id}")
	@Operation(summary = "Get payment by ID", description = "Fetch payment details using ID")
	public ResponseEntity<ResponseMessage<Payment>> getPaymentById(@PathVariable Long id) {
		Payment payment = paymentService.getPaymentById(id);
		return ResponseEntity.ok(new ResponseMessage<>(HttpStatus.OK, "Payment fetched successfully!", payment));
	}
}
