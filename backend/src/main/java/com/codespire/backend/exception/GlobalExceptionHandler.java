package com.codespire.backend.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.validation.ConstraintViolationException;

@RestControllerAdvice
public class GlobalExceptionHandler {
    

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> handelError(MethodArgumentNotValidException exception){

        Map<String, String> errors = new HashMap<>();
        exception.getAllErrors().forEach(error ->{
            errors.put("error",  error.getDefaultMessage());
        });

        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler()
    public ResponseEntity<Map<String,String>> hadelConstraint(ConstraintViolationException exception){
        Map<String, String> errors = new HashMap<>();
        errors.put("error", "Invalid short code format");

        return ResponseEntity.badRequest().body(errors);
    }
}
