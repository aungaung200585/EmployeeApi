package com.aung.employee.exception;

import java.util.List;

import org.springframework.validation.BindingResult;

public class EmpValidationException extends RuntimeException{

	private static final long serialVersionUID = 1L;
	
	private final List<String> messages;

	public EmpValidationException(BindingResult result) {
		messages = result.getFieldErrors().stream()
				.map(a -> a.getDefaultMessage()).toList();
	}
	
	public EmpValidationException(String message) {
        super(message);
        this.messages = List.of(message);
    }
	
	public List<String> getMessages() {
		return messages;
	}
}

