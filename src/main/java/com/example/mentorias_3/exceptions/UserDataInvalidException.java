package com.example.mentorias_3.exceptions;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class UserDataInvalidException extends RuntimeException {
    public UserDataInvalidException(String message) {
        super(message);
    }
}
