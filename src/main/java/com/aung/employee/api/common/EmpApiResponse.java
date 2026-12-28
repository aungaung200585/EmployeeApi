package com.aung.employee.api.common;

public record EmpApiResponse<T>(
		boolean success,
		T payload
		) {

	public static<T> EmpApiResponse<T> success(T payload) {
		return new EmpApiResponse<T>(true, payload);
	}

	public static <T> EmpApiResponse<T> error(T payload) {
        return new EmpApiResponse<>(false, payload);
    }
}
