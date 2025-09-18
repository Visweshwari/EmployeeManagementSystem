package com.product.Binding;

import lombok.Data;

@Data
public class EmployeeResponse {

	private Integer employeeId;
	private String employeeName;
	private String employeeDesignation;
	private String employeeAddress;
	private Double employeeSalary;
}
