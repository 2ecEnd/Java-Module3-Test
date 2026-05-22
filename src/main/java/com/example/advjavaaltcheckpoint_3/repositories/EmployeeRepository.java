package com.example.advjavaaltcheckpoint_3.repositories;

import com.example.advjavaaltcheckpoint_3.entities.employee.Employee;
import com.example.advjavaaltcheckpoint_3.entities.employee.Name;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, UUID> {
    Optional<Employee> findByName(Name name);
}