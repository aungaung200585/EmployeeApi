package com.aung.employee.enun;

public record EmpErrorResponse(String message) {

    public EmpErrorResponse(String message) {
        this.message = message;
    }
}
