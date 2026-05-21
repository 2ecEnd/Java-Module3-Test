package com.example.advjavaaltcheckpoint_3.repositories;

import com.example.advjavaaltcheckpoint_3.dto.EmployeeDto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface EmployeeRepository extends JpaRepository<EmployeeDto, UUID> {
}
