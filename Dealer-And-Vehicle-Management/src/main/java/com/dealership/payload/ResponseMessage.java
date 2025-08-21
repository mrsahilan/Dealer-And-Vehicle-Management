package com.dealership.payload;

import org.springframework.http.HttpStatus;
import java.time.LocalDateTime;

public class ResponseMessage<T> 
{
	private LocalDateTime timestamp;
	private int statusCode;
	private HttpStatus status;
	private String message;
	private T data;

	public ResponseMessage(HttpStatus status, String message, T data) {
		this.timestamp = LocalDateTime.now();
		this.statusCode = status.value();
		this.status = status;
		this.message = message;
		this.data = data;
	}

	public ResponseMessage(HttpStatus status, String message) {
		this(status, message, null);
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public int getStatusCode() {
		return statusCode;
	}

	public HttpStatus getStatus() {
		return status;
	}

	public String getMessage() {
		return message;
	}

	public T getData() {
		return data;
	}
}
