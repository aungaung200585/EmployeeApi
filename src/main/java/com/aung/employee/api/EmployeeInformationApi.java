package com.aung.employee.api;

import java.util.List;

import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aung.employee.api.common.EmpApiResponse;
import com.aung.employee.api.dto.EmpUpdateForm;
import com.aung.employee.api.dto.EmployeeCreateForm;
import com.aung.employee.api.dto.EmployeeInfo;
import com.aung.employee.api.service.EmployeeInformationService;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/com/employee")
public class EmployeeInformationApi {
	
	private final EmployeeInformationService service;
	
	@GetMapping("/all")
	public EmpApiResponse<List<EmployeeInfo>> search() {
		return EmpApiResponse.success(service.search());
	}
	
	@GetMapping("{id}")
	public EmpApiResponse<EmployeeInfo> findById(@PathVariable long id) {
		return EmpApiResponse.success(service.findById(id));
	}
	
	@PostMapping("/create")
	public EmpApiResponse<String> createEmployee(
			HttpServletRequest request,
			@Validated @RequestBody EmployeeCreateForm form, BindingResult result) {
		return EmpApiResponse.success(service.createNewEmp(form));
	}
	
	@PutMapping("{id}")
	public EmpApiResponse<String> editEmployee(
			HttpServletRequest request,
			@Validated @RequestBody EmpUpdateForm form, @PathVariable Long id,
			BindingResult result) {
		return EmpApiResponse.success(service.editEmployeeInfo(form, id));
	}
	
	@DeleteMapping("/delete/{id}")
	EmpApiResponse<String> delete(@PathVariable Long id) {
		return EmpApiResponse.success(service.deleteEmployee(id));
	}

}
