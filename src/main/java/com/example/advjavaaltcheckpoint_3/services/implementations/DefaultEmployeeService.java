package com.example.advjavaaltcheckpoint_3.services.implementations;

import com.example.advjavaaltcheckpoint_3.dto.employee.EmployeeCreateRequest;
import com.example.advjavaaltcheckpoint_3.dto.employee.EmployeeDto;
import com.example.advjavaaltcheckpoint_3.entities.employee.Employee;
import com.example.advjavaaltcheckpoint_3.exceptions.EntityAlreadyExistsException;
import com.example.advjavaaltcheckpoint_3.exceptions.EntityNotFoundException;
import com.example.advjavaaltcheckpoint_3.kafka.EmployeeDtoProducer;
import com.example.advjavaaltcheckpoint_3.mappers.EmployeeMapper;
import com.example.advjavaaltcheckpoint_3.mappers.NameMapper;
import com.example.advjavaaltcheckpoint_3.repositories.EmployeeRepository;
import com.example.advjavaaltcheckpoint_3.services.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class DefaultEmployeeService implements EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;
    private final NameMapper nameMapper;
    private final EmployeeDtoProducer employeeDtoProducer;

    @Override
    public UUID createEmployee(EmployeeCreateRequest request) {
        Optional<Employee> existsEmployee = employeeRepository.findByName(
                nameMapper.dtoToEntity(request.getName())
        );
        if (existsEmployee.isPresent()) {
            throw new EntityAlreadyExistsException("Employee", "Name", request.getName());
        }

        Employee newEmployee = employeeMapper.createRequestToEntity(request);
        employeeRepository.save(newEmployee);

        employeeDtoProducer.sendMessage(employeeMapper.entityToDto(newEmployee));

        return newEmployee.getId();
    }

    @Override
    public EmployeeDto getEmployee(UUID id) {
        Employee entity = employeeRepository.findById(id).orElseThrow(
                () -> new EntityNotFoundException("Employee", "Id", id)
        );

        return employeeMapper.entityToDto(entity);
    }
}