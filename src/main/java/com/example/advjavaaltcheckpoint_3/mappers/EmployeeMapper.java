package com.example.advjavaaltcheckpoint_3.mappers;

import com.example.advjavaaltcheckpoint_3.dto.employee.EmployeeCreateRequest;
import com.example.advjavaaltcheckpoint_3.dto.employee.EmployeeDto;
import com.example.advjavaaltcheckpoint_3.dto.random_user.RandomUserDto;
import com.example.advjavaaltcheckpoint_3.entities.employee.Employee;
import com.example.advjavaaltcheckpoint_3.enums.Gender;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", imports = {
        Gender.class
})
public interface EmployeeMapper {

    Employee createRequestToEntity(EmployeeCreateRequest createRequest);

    EmployeeDto entityToDto(Employee entity);

    @Mapping(target = "dateOfBirth", source = "dob")
    EmployeeCreateRequest randomUserToCreateRequest(RandomUserDto randomUserDto);
}