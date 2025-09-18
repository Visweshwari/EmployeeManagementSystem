package com.product.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.product.Binding.EmployeeRequest;
import com.product.Binding.EmployeeResponse;
import com.product.Service.EmployeeService;

@RestController
public class EmployeeController {

	private EmployeeService empService;

	public EmployeeController(EmployeeService empService) {
		this.empService = empService;
	}

	@PostMapping("/saveEmployee")
	public ResponseEntity<EmployeeResponse> saveEmployeeByData(@RequestBody EmployeeRequest employeeRequest) {
		EmployeeResponse employeeResponse = empService.saveEmployeeData(employeeRequest);
		return new ResponseEntity<EmployeeResponse>(employeeResponse, HttpStatus.CREATED);
	}

	@GetMapping("/getEmployeeByName")
	public ResponseEntity<List<EmployeeResponse>> getEmployeeDetailsByName(@RequestParam("employeename") String employeeName) {
		List<EmployeeResponse> employeeDataByName = empService.getEmployeeDataByName(employeeName);
		return new ResponseEntity<List<EmployeeResponse>>(employeeDataByName, HttpStatus.OK);

	}

	@GetMapping("/getEmployeeId/{employeeid}")
	public ResponseEntity<EmployeeResponse> getEmployeeById(@PathVariable("employeeid") Integer employeeId) {
		EmployeeResponse employeebyId = empService.getEmployeeDataById(employeeId);
		return new ResponseEntity<EmployeeResponse>(employeebyId, HttpStatus.OK);

	}

	@PutMapping("/updateEmployee/{employeeid}")
	public ResponseEntity<EmployeeResponse> updateEmployeeData(@PathVariable("employeeid") Integer employeeId,
			@RequestBody EmployeeRequest employeeRequest) {
		EmployeeResponse employeeDetails = empService.updateEmployeeDetails(employeeId, employeeRequest);
		return new ResponseEntity<EmployeeResponse>(employeeDetails, HttpStatus.CREATED);
	}

	@DeleteMapping("deleteEmployee/{employeeid}")
	public ResponseEntity<String> deleteEmployeeById(@PathVariable("employeeid") Integer employeeId) {
		String msg = null;
		boolean deleteEmployee = empService.deleteEmployee(employeeId);
		if (deleteEmployee) {
			msg = "Employee Delete Successfully";
		} else {
			msg = "Failed to delete the Employee";
		}
		return new ResponseEntity<String>(msg, HttpStatus.OK);
	}

}
