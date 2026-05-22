package com.example.advjavaaltcheckpoint_3.mappers;

import com.example.advjavaaltcheckpoint_3.dto.employee.EmployeeCreateRequest;
import com.example.advjavaaltcheckpoint_3.dto.employee.EmployeeDto;
import com.example.advjavaaltcheckpoint_3.entities.employee.Employee;
import com.example.advjavaaltcheckpoint_3.enums.Gender;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", imports = {
        Gender.class
})
public interface EmployeeMapper {

    Employee createRequestToEntity(EmployeeCreateRequest createRequest);

    EmployeeDto entityToDto(Employee entity);
}