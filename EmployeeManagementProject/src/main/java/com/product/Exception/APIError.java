package com.product.Exception;

import lombok.Data;

@Data
public class APIError {

	private String errorCode;
	private String message;
}
