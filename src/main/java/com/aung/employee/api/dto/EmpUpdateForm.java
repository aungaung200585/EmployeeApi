package com.aung.employee.api.dto;

import java.math.BigDecimal;

import org.springframework.util.StringUtils;

import com.aung.employee.entity.Employee;
import com.aung.employee.enun.Position;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Positive;

public record EmpUpdateForm(
		String name,
		@Email(message = "Email must be valid")
		String email,
		String position,
		@Positive(message = "Salary must be a positive number")
		BigDecimal salary
		) {
	
	public void convertEmpInfo(Employee employee) {
		
		if(StringUtils.hasLength(name)) {
			employee.setName(name);
		}

		if(null != salary) {
			employee.setSalary(salary);
		}

	}
}
