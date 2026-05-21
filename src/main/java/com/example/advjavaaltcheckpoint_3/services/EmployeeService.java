package com.example.advjavaaltcheckpoint_3.services;

import com.example.advjavaaltcheckpoint_3.dto.EmployeeCreateRequest;
import com.example.advjavaaltcheckpoint_3.dto.EmployeeDto;

import java.util.UUID;

public interface EmployeeService {

    UUID createEmployee(EmployeeCreateRequest request);

    EmployeeDto getEmployee(UUID id);
}