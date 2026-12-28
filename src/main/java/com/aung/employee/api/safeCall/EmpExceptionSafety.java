package com.aung.employee.api.safeCall;

import java.util.Optional;

import com.aung.employee.exception.EmpApiException;

public class EmpExceptionSafety {

	public static<T> T safeCallNoEmployee(Optional<T> result, Long id) {
		return result.orElseThrow(() -> new EmpApiException("employee.entity.notFound", id));
	}
}
