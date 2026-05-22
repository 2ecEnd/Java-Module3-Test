package com.example.advjavaaltcheckpoint_3.dto.employee;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TimezoneDto {
    @NotBlank
    private String offset;

    @NotBlank
    private String description;
}