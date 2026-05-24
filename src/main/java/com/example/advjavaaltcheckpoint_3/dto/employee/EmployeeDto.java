package com.example.advjavaaltcheckpoint_3.dto.employee;

import com.example.advjavaaltcheckpoint_3.enums.Gender;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeDto {
    @NotNull
    private UUID id;

    @NotNull
    private Gender gender;

    @NotNull
    private NameDto name;

    @NotNull
    private LocationDto location;

    @NotBlank
    private String email;
    /*
    @NotNull
    private LoginDto login;
    */

    @NotNull
    private TimeData dateOfBirth;
}