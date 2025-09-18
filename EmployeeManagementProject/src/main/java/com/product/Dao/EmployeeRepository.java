package com.product.Dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

public interface EmployeeRepository extends CrudRepository<Employee, Integer> {
	@Query(value = "select * from Employee_Data where employee_name=:employeeName", nativeQuery = true)
	public Optional<List<Employee>> getCompleteEmployeeDataByUsingName(String employeeName);
}
