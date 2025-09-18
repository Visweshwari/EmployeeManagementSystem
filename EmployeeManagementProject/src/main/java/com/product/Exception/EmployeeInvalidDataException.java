package com.product.Exception;

public class EmployeeInvalidDataException extends RuntimeException {

	public EmployeeInvalidDataException() {

	}

	public EmployeeInvalidDataException(String message) {
		super(message);
	}

}
