package com.example.advjavaaltcheckpoint_3.controllers;

import com.example.advjavaaltcheckpoint_3.dto.employee.ApiResponse;
import com.example.advjavaaltcheckpoint_3.dto.employee.ErrorMessage;
import com.example.advjavaaltcheckpoint_3.exceptions.EntityAlreadyExistsException;
import com.example.advjavaaltcheckpoint_3.exceptions.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {
    @ExceptionHandler(EntityAlreadyExistsException.class)
    public ResponseEntity<ApiResponse<Void>> entityAlreadyExistsExceptionHandler(EntityAlreadyExistsException ex) {
        ErrorMessage error = new ErrorMessage("EMPLOYEE_ALREADY_EXISTS", ex.getMessage());

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(ApiResponse.failure(error));
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> EntityNotFoundExceptionHandler(EntityNotFoundException ex) {
        ErrorMessage error = new ErrorMessage("EMPLOYEE_NOT_FOUND", ex.getMessage());

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.failure(error));
    }
}