package com.aung.employee.api.service;

import java.util.List;
import java.util.Locale;
import java.util.function.Function;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import com.aung.employee.api.dto.EmpUpdateForm;
import com.aung.employee.api.dto.EmployeeCreateForm;
import com.aung.employee.api.dto.EmployeeInfo;
import com.aung.employee.api.safeCall.EmpExceptionSafety;
import com.aung.employee.entity.Employee;
import com.aung.employee.entity.repo.EmployeeRepo;
import com.aung.employee.enun.Position;
import com.aung.employee.exception.EmpApiException;
import com.aung.employee.exception.EmpDuplicateEmailException;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class EmployeeInformationService {
	
	private final EmployeeRepo empRepo;

	public List<EmployeeInfo> search() {
		
		var employeeList = empRepo.queryAll(queryFunc());
		return employeeList;	
	}
	
	private Function<CriteriaBuilder, CriteriaQuery<EmployeeInfo>> queryFunc() {

		return cb -> {
			var cq = cb.createQuery(EmployeeInfo.class);
			var root = cq.from(Employee.class);
			EmployeeInfo.from(cq, root, cb);
			return cq;
		};
	}

	public EmployeeInfo findById(Long id) {
		var employee = EmpExceptionSafety.safeCallNoEmployee(empRepo.findById(id), id);
		return EmployeeInfo.from(employee);
	}


	public String createNewEmp(EmployeeCreateForm form) {
		
		var position = validatePosition(form.position());
		var email = form.email().trim();
	    if (empRepo.existsByEmail(email)) {
	        throw new EmpDuplicateEmailException("Email already exists: " + email);
	    }
	    
		var newEmp = new Employee();
		newEmp.setName(form.name());
		newEmp.setEmail(email);
		newEmp.setPosition(position);	
		newEmp.setSalary(form.salary());
		
		try {
	        empRepo.save(newEmp);
	        return "Create New Employee Successfully";
	    } catch (Exception ex) {
	        throw new EmpApiException("employee.create.failed", form.name());
	    }
	}
	
	private Position validatePosition(String position) {
	    if (position == null || position.isBlank()) {
	        throw new EmpApiException("employee.position.required");
	    }

	    var normalized = position.trim().toUpperCase(Locale.ROOT);

	    try {
	        return Position.valueOf(normalized);
	    } catch (IllegalArgumentException ex) {
	        throw new EmpApiException("employee.position.invalid");
	    }
	}

	
	public String editEmployeeInfo(EmpUpdateForm form, Long id) {
		
		var employee = EmpExceptionSafety.safeCallNoEmployee(empRepo.findById(id), id);

			form.convertEmpInfo(employee);
			
			if(StringUtils.hasLength(form.position())) {
				var position = validatePosition(form.position());
				employee.setPosition(position);
			}
			if(StringUtils.hasLength(form.email())) {
				var email = form.email().trim();
				if (empRepo.existsByEmail(email)) {
					throw new EmpDuplicateEmailException("Email already exists: " + email);
				}
				employee.setEmail(form.email().trim());
			}
			
			try {
				empRepo.save(employee);
				return "Update Employee Information Successfully";     
	       } catch (Exception ex) {	
	            throw new EmpApiException("employee.update.failed", employee.getId());
	    }
	}
	
	public String deleteEmployee(Long id) {
		var employee = EmpExceptionSafety.safeCallNoEmployee(empRepo.findById(id), id);

		empRepo.delete(employee);
		return "Employee Infomation Deleted Successfully";
	}

}
