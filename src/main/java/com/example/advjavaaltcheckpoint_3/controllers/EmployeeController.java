package com.example.advjavaaltcheckpoint_3.controllers;

import com.example.advjavaaltcheckpoint_3.dto.employee.ApiResponse;
import com.example.advjavaaltcheckpoint_3.dto.employee.EmployeeCreateRequest;
import com.example.advjavaaltcheckpoint_3.dto.employee.EmployeeDto;
import com.example.advjavaaltcheckpoint_3.services.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class EmployeeController {
    private final EmployeeService employeeService;

    @PostMapping("/employee")
    public ResponseEntity<ApiResponse<UUID>> createEntity(@RequestBody @Valid EmployeeCreateRequest request) {
        UUID created = employeeService.createEmployee(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(created));
    }

    @GetMapping("/employee/{id}")
    public ResponseEntity<ApiResponse<EmployeeDto>> getEntity(@PathVariable(name = "id") UUID request) {
        EmployeeDto employee = employeeService.getEmployee(request);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success(employee));
    }
}
