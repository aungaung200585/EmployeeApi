package com.aung.employee.exception.handler;

import java.util.List;

import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.aung.employee.api.common.EmpApiResponse;
import com.aung.employee.enun.EmpErrorResponse;
import com.aung.employee.exception.EmpApiException;
import com.aung.employee.exception.EmpDuplicateEmailException;
import com.aung.employee.exception.EmpValidationException;

import lombok.RequiredArgsConstructor;

@RestControllerAdvice
@RequiredArgsConstructor
public class EmpExceptionHandler {

    private final MessageSource messageSource;

    @ExceptionHandler(EmpApiException.class)
    @ResponseStatus(code = HttpStatus.BAD_REQUEST)
    public EmpApiResponse<EmpErrorResponse> handleEmpException(
            EmpApiException e) {

        String message = messageSource.getMessage(
            e.getMessage(),
            e.getArgs(),
            LocaleContextHolder.getLocale()
        );

        return EmpApiResponse.error(new EmpErrorResponse(message));
    }
    
    @ExceptionHandler(EmpValidationException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)	
    public EmpApiResponse<List<String>> handleEmpValidation(EmpValidationException e) {
        return EmpApiResponse.error(e.getMessages());
    }
    
    @ExceptionHandler(EmpDuplicateEmailException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public EmpApiResponse<EmpErrorResponse> handleDuplicateEmail(EmpDuplicateEmailException e) {
        return EmpApiResponse.error(new EmpErrorResponse(e.getMessage()));
    }
}
