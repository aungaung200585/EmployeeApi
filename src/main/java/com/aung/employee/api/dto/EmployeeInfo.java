package com.aung.employee.api.dto;
import java.math.BigDecimal;

import com.aung.employee.entity.Employee;
import com.aung.employee.enun.Position;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

public record EmployeeInfo(
		Long empId,
		String empName,
		String empEmail,
		Position empPosition,
		BigDecimal empSalary
		) {
	
	 public static EmployeeInfo from(Employee emp) {
		 return new EmployeeInfo(
				 emp.getId(), 
				 emp.getName(), 
				 emp.getEmail(), 
				 emp.getPosition(), 
				 emp.getSalary());
	 }
	
	 public static void from(CriteriaQuery<EmployeeInfo> cq, Root<Employee> root, CriteriaBuilder cb) {
	        cq.select(cb.construct(
	                EmployeeInfo.class,
	                root.get("id"),
	                root.get("name"),
	                root.get("email"),
	                root.get("position"),
	                root.get("salary")
	        ));
	    }
}
