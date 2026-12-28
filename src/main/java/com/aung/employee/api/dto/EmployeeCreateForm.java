package com.aung.employee.api.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record EmployeeCreateForm(
		@NotBlank(message = "Name is required")
	    String name,

	    @NotBlank(message = "Email is required")
	    @Email(message = "Email must be valid")
	    String email,

	    @NotBlank(message = "Position is required")
        String position,

	    @NotNull(message = "Salary is required")
	    @Positive(message = "Salary must be a positive number")
	    BigDecimal salary
		) {
	
}
