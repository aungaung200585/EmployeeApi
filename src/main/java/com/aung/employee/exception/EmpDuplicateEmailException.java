package com.aung.employee.exception;

public class EmpDuplicateEmailException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public EmpDuplicateEmailException(String message) {
        super(message);
    }
}
