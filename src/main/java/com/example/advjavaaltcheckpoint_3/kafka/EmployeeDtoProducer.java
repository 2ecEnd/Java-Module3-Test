package com.example.advjavaaltcheckpoint_3.kafka;

import com.example.advjavaaltcheckpoint_3.dto.employee.EmployeeDto;

public interface EmployeeDtoProducer {
    default void sendMessage(EmployeeDto data) {}
}