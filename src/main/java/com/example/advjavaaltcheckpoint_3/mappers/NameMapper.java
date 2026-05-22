package com.example.advjavaaltcheckpoint_3.mappers;

import com.example.advjavaaltcheckpoint_3.dto.employee.NameDto;
import com.example.advjavaaltcheckpoint_3.entities.employee.Name;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface NameMapper {
    Name dtoToEntity(NameDto dto);
}