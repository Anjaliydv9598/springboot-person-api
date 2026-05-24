package com.qsp.person_api.exception;

public class PersonNotFoundException extends RuntimeException{

    private String message;

    public PersonNotFoundException(String message){
        this.message = message;
    }

    @Override
    public String getMessage() {
        return message;
    }
}