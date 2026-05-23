package com.example.advjavaaltcheckpoint_3.dto.random_user;

import com.example.advjavaaltcheckpoint_3.dto.employee.TimeData;
import com.example.advjavaaltcheckpoint_3.dto.employee.LocationDto;
import com.example.advjavaaltcheckpoint_3.dto.employee.LoginDto;
import com.example.advjavaaltcheckpoint_3.dto.employee.NameDto;
import com.example.advjavaaltcheckpoint_3.enums.Gender;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RandomUserDto {
    @NotNull
    private Gender gender;

    @NotNull
    private NameDto name;

    @NotNull
    private LocationDto location;

    @NotBlank
    private String email;

    @NotNull
    private LoginDto login;

    @NotNull
    private TimeData dob;

    @NotNull
    private TimeData registered;

    @NotBlank
    private String phone;

    @NotBlank
    private String cell;

    @NotBlank
    private String nat;
}