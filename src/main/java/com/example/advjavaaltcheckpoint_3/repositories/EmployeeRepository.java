package com.example.advjavaaltcheckpoint_3.repositories;

import com.example.advjavaaltcheckpoint_3.entities.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, UUID> {
}
