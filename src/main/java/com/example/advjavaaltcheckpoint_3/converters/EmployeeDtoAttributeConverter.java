package com.example.advjavaaltcheckpoint_3.converters;

import com.example.advjavaaltcheckpoint_3.dto.employee.EmployeeDto;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import lombok.RequiredArgsConstructor;

@Converter
@RequiredArgsConstructor
public class EmployeeDtoAttributeConverter implements AttributeConverter<EmployeeDto, String> {
    private static final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public String convertToDatabaseColumn(EmployeeDto address) {
        try {
            return objectMapper.writeValueAsString(address);
        } catch (JsonProcessingException jpe) {
            return null;
        }
    }

    @Override
    public EmployeeDto convertToEntityAttribute(String value) {
        try {
            return objectMapper.readValue(value, EmployeeDto.class);
        } catch (JsonProcessingException e) {
            return null;
        }
    }
}