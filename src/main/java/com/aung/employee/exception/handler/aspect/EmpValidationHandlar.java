package com.aung.employee.exception.handler.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.context.annotation.Configuration;
import org.springframework.validation.BindingResult;

import com.aung.employee.exception.EmpValidationException;

@Aspect
@Configuration
public class EmpValidationHandlar {

	@Pointcut("@within(org.springframework.web.bind.annotation.RestController)")
	public void apiMethods() {}
	
	@Before(value = "apiMethods() and args(..,result)", argNames = "result")
	public void handle(BindingResult result) {
		if(result.hasErrors()) {
			throw new EmpValidationException(result);
		}
	}
}
