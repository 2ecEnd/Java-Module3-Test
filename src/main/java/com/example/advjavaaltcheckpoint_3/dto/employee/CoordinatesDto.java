package com.example.advjavaaltcheckpoint_3.dto.employee;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CoordinatesDto {
    private Double latitude;
    private Double longitude;
}