package com.example.advjavaaltcheckpoint_3.dto.employee;

import com.example.advjavaaltcheckpoint_3.enums.Gender;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeCreateRequest {
    private Gender gender;
    private NameDto name;
    private LocationDto location;
    private String email;
    private LoginDto login;
    private DateOfBirthDto dateOfBirth;
}