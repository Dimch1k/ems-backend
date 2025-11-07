package com.example.emsbackend.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(code = HttpStatus.BAD_REQUEST)
public class EmployeeException extends RuntimeException{

    public EmployeeException(String message) {
        super(message);
    }
}
