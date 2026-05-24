package com.qsp.person_api.exception;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ErrorResponseStructure {
    private int statusCode;
    private String errorMessage;
}
