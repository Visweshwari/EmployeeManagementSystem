package com.product.Exception;

public class EmployeeIdNotFoundException extends RuntimeException {

	public EmployeeIdNotFoundException() {

	}

	public EmployeeIdNotFoundException(String message) {
		super(message);
	}

}
