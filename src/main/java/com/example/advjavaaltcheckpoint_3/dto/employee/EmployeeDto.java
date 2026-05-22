package com.example.advjavaaltcheckpoint_3.dto.employee;

import com.example.advjavaaltcheckpoint_3.enums.Gender;
import lombok.*;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeDto {
    private UUID id;
    private Gender gender;
    private NameDto name;
    private LocationDto location;
    private String email;
    private LoginDto login;
    private DateOfBirthDto dateOfBirth;
}