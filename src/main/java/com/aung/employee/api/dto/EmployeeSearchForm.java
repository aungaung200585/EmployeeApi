package com.aung.employee.api.dto;

import java.math.BigDecimal;

import com.aung.employee.enun.Position;

public record EmployeeSearchForm(
		Long id,
		String name,
		String email,
		Position postion,
		BigDecimal salary
		) {

}
