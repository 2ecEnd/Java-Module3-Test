package com.example.advjavaaltcheckpoint_3.services.implementations;

import com.example.advjavaaltcheckpoint_3.dto.employee.EmployeeCreateRequest;
import com.example.advjavaaltcheckpoint_3.dto.employee.EmployeeDto;
import com.example.advjavaaltcheckpoint_3.entities.Outbox;
import com.example.advjavaaltcheckpoint_3.entities.employee.Employee;
import com.example.advjavaaltcheckpoint_3.exceptions.EntityAlreadyExistsException;
import com.example.advjavaaltcheckpoint_3.exceptions.EntityNotFoundException;
import com.example.advjavaaltcheckpoint_3.kafka.EmployeeDtoProducer;
import com.example.advjavaaltcheckpoint_3.mappers.EmployeeMapper;
import com.example.advjavaaltcheckpoint_3.mappers.NameMapper;
import com.example.advjavaaltcheckpoint_3.repositories.EmployeeRepository;
import com.example.advjavaaltcheckpoint_3.repositories.OutboxRepository;
import com.example.advjavaaltcheckpoint_3.services.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class DefaultEmployeeService implements EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final OutboxRepository outboxRepository;
    private final EmployeeMapper employeeMapper;
    private final NameMapper nameMapper;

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

        ObjectMapper mapper = new ObjectMapper();
        String json = mapper.writeValueAsString(employeeMapper.entityToDto(newEmployee));
        Outbox outbox = Outbox.builder()
                .payloadType(EmployeeDto.class.getSimpleName())
                .payload(json)
                .build();
        outboxRepository.save(outbox);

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