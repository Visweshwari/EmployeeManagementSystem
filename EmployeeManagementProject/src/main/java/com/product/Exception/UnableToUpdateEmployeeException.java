package com.product.Exception;

public class UnableToUpdateEmployeeException extends RuntimeException {

	public UnableToUpdateEmployeeException() {

	}

	public UnableToUpdateEmployeeException(String message) {
		super(message);
	}
}
