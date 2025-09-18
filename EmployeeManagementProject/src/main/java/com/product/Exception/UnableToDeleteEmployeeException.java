package com.product.Exception;

public class UnableToDeleteEmployeeException extends RuntimeException {

	public UnableToDeleteEmployeeException() {

	}

	public UnableToDeleteEmployeeException(String message) {
		super(message);
	}
}
