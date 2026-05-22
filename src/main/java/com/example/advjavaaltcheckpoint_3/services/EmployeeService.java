package com.example.advjavaaltcheckpoint_3.services;

import com.example.advjavaaltcheckpoint_3.dto.employee.EmployeeCreateRequest;
import com.example.advjavaaltcheckpoint_3.dto.employee.EmployeeDto;

import java.util.UUID;

public interface EmployeeService {

    UUID createEmployee(EmployeeCreateRequest request);

    EmployeeDto getEmployee(UUID id);
}