package com.qsp.person_api.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(PersonNotFoundException.class)
    public ErrorResponseStructure handlePersonNotFoundException(PersonNotFoundException e){
        ErrorResponseStructure error = new ErrorResponseStructure();
        error.setStatusCode(404);
        error.setErrorMessage(e.getMessage());
        return error;
    }
}
