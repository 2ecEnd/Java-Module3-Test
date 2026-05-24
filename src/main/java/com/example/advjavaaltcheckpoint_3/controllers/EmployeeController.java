package com.example.advjavaaltcheckpoint_3.controllers;

import com.example.advjavaaltcheckpoint_3.dto.ApiResponse;
import com.example.advjavaaltcheckpoint_3.dto.employee.EmployeeCreateRequest;
import com.example.advjavaaltcheckpoint_3.dto.employee.EmployeeDto;
import com.example.advjavaaltcheckpoint_3.services.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Controller
@RequiredArgsConstructor
public class EmployeeController {
    private final EmployeeService employeeService;

    @PostMapping("/employee")
    @ResponseBody
    public ResponseEntity<ApiResponse<UUID>> createEmployee(@RequestBody @Valid EmployeeCreateRequest request) {
        UUID created = employeeService.createEmployee(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(created));
    }

    @GetMapping("/employee/{id}")
    @ResponseBody
    public ResponseEntity<ApiResponse<EmployeeDto>> getEmployee(@PathVariable(name = "id") UUID request) {
        EmployeeDto employee = employeeService.getEmployee(request);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success(employee));
    }

    @GetMapping("/employee/{id}/html")
    public String getDocument(@PathVariable(name = "id") UUID request, Model model) {
        EmployeeDto employee = employeeService.getEmployee(request);
        model.addAttribute("employee", employee);
        return "employee";
    }
}
