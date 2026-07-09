package com.project.resumebuilder.exception;


import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,Object>> handelValidationExceptions(MethodArgumentNotValidException ex) {

        log.info("inside global exception handler -handelValidationExceptions ");
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach(
                error -> {
                    String fieldName = ((FieldError) error).getField();
                    String errorMessage = error.getDefaultMessage();
                    errors.put(fieldName, errorMessage);

                });
        Map<String,Object> response =new HashMap<>();
        response.put("message","validation Error");
        response.put("errors",errors);

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(ResouceExistsException.class)
    public ResponseEntity<Map<String,Object>> handelResponseexistsException(ResouceExistsException ex){

        log.info("inside global exception handler -handelResponseexistsException ");

        Map<String,Object> response = new HashMap<>();

        response.put("message","ResourseExists");
        response.put("errors",ex.getMessage());

        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }

    @ExceptionHandler(Exception.class)
    ResponseEntity<Map<String,Object>> handelGeniricException(Exception ex)
    {
        log.info("inside global exception handler - handelGeniricException ");
        Map<String,Object> response =new HashMap<>();

        response.put("message","something went wrong contact admistrater");
        response.put("errors",ex.getMessage());

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
}
