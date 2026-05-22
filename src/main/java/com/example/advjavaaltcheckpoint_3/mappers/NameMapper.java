package com.example.advjavaaltcheckpoint_3.mappers;

import com.example.advjavaaltcheckpoint_3.dto.NameDto;
import com.example.advjavaaltcheckpoint_3.entities.Name;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface NameMapper {
    Name dtoToEntity(NameDto dto);
}