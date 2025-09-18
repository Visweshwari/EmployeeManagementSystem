package com.product.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.product.Binding.EmployeeRequest;
import com.product.Binding.EmployeeResponse;
import com.product.Dao.Employee;
import com.product.Dao.EmployeeRepository;
import com.product.Exception.EmployeeIdNotFoundException;
import com.product.Exception.EmployeeInvalidDataException;
import com.product.Exception.UnableToDeleteEmployeeException;
import com.product.Exception.UnableToUpdateEmployeeException;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	private final EmployeeRepository empRepo;
	
	public EmployeeServiceImpl(EmployeeRepository empRepo) {
		this.empRepo = empRepo;
	}

	@Override
	public EmployeeResponse saveEmployeeData(EmployeeRequest request) {
		Employee empEntity = new Employee();
		BeanUtils.copyProperties(request, empEntity);

		return Optional.ofNullable(empRepo.save(empEntity))
				.map(saved -> {
					EmployeeResponse response = new EmployeeResponse();
					BeanUtils.copyProperties(saved, response);
					return response;
				})
				.orElseThrow(() -> new EmployeeInvalidDataException("Unable to register the employee"));
	}

	@Override
	public EmployeeResponse getEmployeeDataById(Integer employeeId) {
		return empRepo.findById(employeeId)
				.map(entity -> {
					EmployeeResponse response = new EmployeeResponse();
					BeanUtils.copyProperties(entity, response);
					return response;
				})
				.orElseThrow(() -> new EmployeeIdNotFoundException("Employee not Found by Id: " + employeeId));
	}

	@Override
	public List<EmployeeResponse> getAllEmployeeData() {
		return StreamSupport.stream(empRepo.findAll().spliterator(), false)
				.map(emp -> {
					EmployeeResponse response = new EmployeeResponse();
					BeanUtils.copyProperties(emp, response);
					return response;
				})
				.collect(Collectors.toList());
	}

	@Override
	public List<EmployeeResponse> getEmployeeDataByName(String employeeName) {
		return empRepo.getCompleteEmployeeDataByUsingName(employeeName)
				.map(list -> list.stream()
						.map(emp -> {
							EmployeeResponse response = new EmployeeResponse();
							BeanUtils.copyProperties(emp, response);
							return response;
						})
						.collect(Collectors.toList()))
				.orElseGet(() -> new java.util.ArrayList<>());
	}

	@Override
	public EmployeeResponse updateEmployeeDetails(Integer employeeId, EmployeeRequest request) {
		return empRepo.findById(employeeId)
				.map(emp -> {
					Optional.ofNullable(request.getEmployeeName())
							.filter(name -> !name.isEmpty())
							.ifPresent(emp::setEmployeeName);

					Optional.ofNullable(request.getEmployeeDesignation())
							.filter(des -> !des.isEmpty())
							.ifPresent(emp::setEmployeeDesignation);

					Optional.ofNullable(request.getEmployeeAddress())
							.filter(addr -> !addr.isEmpty())
							.ifPresent(emp::setEmployeeAddress);

					Optional.ofNullable(request.getEmployeeSalary())
							.ifPresent(emp::setEmployeeSalary);

					Employee updated = empRepo.save(emp);
					EmployeeResponse response = new EmployeeResponse();
					BeanUtils.copyProperties(updated, response);
					return response;
				})
				.orElseThrow(() -> new UnableToUpdateEmployeeException("Employee Id not Found to Update Data"));
	}

	@Override
	public boolean deleteEmployee(Integer employeeId) {
		return empRepo.findById(employeeId)
				.map(emp -> {
					empRepo.deleteById(employeeId);
					return true;
				})
				.orElseThrow(() -> new UnableToDeleteEmployeeException("Failed to Delete an Employee Data"));
	}

}
