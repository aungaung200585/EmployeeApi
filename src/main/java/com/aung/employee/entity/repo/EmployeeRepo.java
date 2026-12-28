package com.aung.employee.entity.repo;

import com.aung.employee.entity.Employee;

public interface EmployeeRepo extends EmployeeRepoBase<Employee, Long>{
	
	boolean existsByEmail(String email);

}
