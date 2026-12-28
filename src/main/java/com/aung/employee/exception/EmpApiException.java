package com.aung.employee.exception;

public class EmpApiException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    private final Object[] args;

    public EmpApiException(String message, Object... args) {
        super(message);
        this.args = args;
    }

    public Object[] getArgs() {
        return args;
    }
}
