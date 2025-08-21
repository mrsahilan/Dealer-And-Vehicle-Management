package com.dealership.exception;

import com.dealership.payload.ResponseMessage;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

	// ================== DEALER EXCEPTIONS ==================

	@ExceptionHandler(DealerNotFoundException.class)
	public ResponseEntity<ResponseMessage<?>> handleDealerNotFound(DealerNotFoundException ex) {
		return new ResponseEntity<>(new ResponseMessage<>(HttpStatus.NOT_FOUND, ex.getMessage()), HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(InvalidDealerDataException.class)
	public ResponseEntity<ResponseMessage<?>> handleInvalidDealerData(InvalidDealerDataException ex) {
		return new ResponseEntity<>(new ResponseMessage<>(HttpStatus.BAD_REQUEST, ex.getMessage()),
				HttpStatus.BAD_REQUEST);
	}

	// ================== VEHICLE EXCEPTIONS ==================

	@ExceptionHandler(VehicleNotFoundException.class)
	public ResponseEntity<ResponseMessage<?>> handleVehicleNotFound(VehicleNotFoundException ex) {
		return new ResponseEntity<>(new ResponseMessage<>(HttpStatus.NOT_FOUND, ex.getMessage()), HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(DuplicateVehicleException.class)
	public ResponseEntity<ResponseMessage<?>> handleDuplicateVehicle(DuplicateVehicleException ex) {
		return new ResponseEntity<>(new ResponseMessage<>(HttpStatus.CONFLICT, ex.getMessage()), HttpStatus.CONFLICT);
	}

	@ExceptionHandler(InvalidVehicleDataException.class)
	public ResponseEntity<ResponseMessage<?>> handleInvalidVehicleData(InvalidVehicleDataException ex) {
		return new ResponseEntity<>(new ResponseMessage<>(HttpStatus.BAD_REQUEST, ex.getMessage()),
				HttpStatus.BAD_REQUEST);
	}

	// ================== PAYMENT EXCEPTIONS ==================

	@ExceptionHandler(PaymentNotFoundException.class)
	public ResponseEntity<ResponseMessage<?>> handlePaymentNotFound(PaymentNotFoundException ex) {
		return new ResponseEntity<>(new ResponseMessage<>(HttpStatus.NOT_FOUND, ex.getMessage()), HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(InsufficientBalanceException.class)
	public ResponseEntity<ResponseMessage<?>> handleInsufficientBalance(InsufficientBalanceException ex) {
		return new ResponseEntity<>(new ResponseMessage<>(HttpStatus.BAD_REQUEST, ex.getMessage()),
				HttpStatus.BAD_REQUEST);
	}

	@ExceptionHandler(InvalidPaymentDetailsException.class)
	public ResponseEntity<ResponseMessage<?>> handleInvalidPaymentDetails(InvalidPaymentDetailsException ex) {
		return new ResponseEntity<>(new ResponseMessage<>(HttpStatus.BAD_REQUEST, ex.getMessage()),
				HttpStatus.BAD_REQUEST);
	}

	// ================== GLOBAL EXCEPTION ==================

	@ExceptionHandler(Exception.class)
	public ResponseEntity<ResponseMessage<?>> handleGlobalException(Exception ex) {
		return new ResponseEntity<>(
				new ResponseMessage<>(HttpStatus.INTERNAL_SERVER_ERROR, "Something went wrong: " + ex.getMessage()),
				HttpStatus.INTERNAL_SERVER_ERROR);
	}
}
