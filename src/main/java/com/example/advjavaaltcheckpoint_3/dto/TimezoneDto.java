package com.example.advjavaaltcheckpoint_3.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TimezoneDto {

    private String offset;

    private String description;
}