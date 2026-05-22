package com.example.advjavaaltcheckpoint_3.dto.employee;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TimezoneDto {
    private String offset;
    private String description;
}