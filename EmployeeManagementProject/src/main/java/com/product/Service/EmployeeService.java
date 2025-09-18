package com.product.Service;

import java.util.List;

import com.product.Binding.EmployeeRequest;
import com.product.Binding.EmployeeResponse;

public interface EmployeeService {
	
	public EmployeeResponse saveEmployeeData(EmployeeRequest request);
	
	public EmployeeResponse getEmployeeDataById(Integer employeeId);
	
    public List<EmployeeResponse> getAllEmployeeData();
    
    public List<EmployeeResponse> getEmployeeDataByName(String employeeName);
    
    public EmployeeResponse updateEmployeeDetails(Integer employeeId, EmployeeRequest request);
    
    public boolean deleteEmployee(Integer employeeId);
}
