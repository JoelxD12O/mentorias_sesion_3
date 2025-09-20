package com.example.mentorias_3;

import com.example.mentorias_3.exceptions.UserDataInvalidException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {
    // Aquí puedes agregar manejadores de excepciones personalizados si es necesario

    @ExceptionHandler(UserDataInvalidException.class)
    public ResponseEntity<Object> handleUserDataInvalidException(UserDataInvalidException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handleException(Exception ex) {
        String mensaje = "Ha ocurrido un error inesperado. Por favor, conéctate a soporte.";
        return new ResponseEntity<>(mensaje, HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
