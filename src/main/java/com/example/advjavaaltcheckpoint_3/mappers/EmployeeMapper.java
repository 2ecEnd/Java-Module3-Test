package com.example.advjavaaltcheckpoint_3.mappers;

import com.example.advjavaaltcheckpoint_3.dto.EmployeeCreateRequest;
import com.example.advjavaaltcheckpoint_3.dto.EmployeeDto;
import com.example.advjavaaltcheckpoint_3.entities.Employee;
import com.example.advjavaaltcheckpoint_3.enums.Gender;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", imports = {
        Gender.class
})
public interface EmployeeMapper {

    Employee createRequestToEntity(EmployeeCreateRequest createRequest);

    EmployeeDto entityToDto(Employee entity);
}