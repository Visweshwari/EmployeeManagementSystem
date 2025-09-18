package com.product.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(EmployeeInvalidDataException.class)
	public ResponseEntity<APIError> HandleEmployeeInvalidDataException(EmployeeInvalidDataException ex) {
		APIError api = new APIError();
		api.setErrorCode("EX103");
		api.setMessage(ex.getMessage());
		return new ResponseEntity<APIError>(api, HttpStatus.INTERNAL_SERVER_ERROR);
	}

	@ExceptionHandler(EmployeeIdNotFoundException.class)
	public ResponseEntity<APIError> HandleEmployeeIdNotFoundException(EmployeeIdNotFoundException ex) {
		APIError api = new APIError();
		api.setErrorCode("EX202");
		api.setMessage(ex.getMessage());
		return new ResponseEntity<APIError>(api, HttpStatus.BAD_REQUEST);
	}

	@ExceptionHandler(UnableToUpdateEmployeeException.class)
	public ResponseEntity<APIError> HandleUnableToUpdateEmployeeException(UnableToUpdateEmployeeException ex) {
		APIError api = new APIError();
		api.setErrorCode("EX305");
		api.setMessage(ex.getMessage());
		return new ResponseEntity<APIError>(api, HttpStatus.INTERNAL_SERVER_ERROR);
	}

	@ExceptionHandler(UnableToDeleteEmployeeException.class)
	public ResponseEntity<APIError> HandleUnableToDeleteEmployeeException(UnableToDeleteEmployeeException ex) {
		APIError api = new APIError();
		api.setErrorCode("EX310");
		api.setMessage(ex.getMessage());
		return new ResponseEntity<APIError>(api, HttpStatus.INTERNAL_SERVER_ERROR);
	}
}
