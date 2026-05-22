package com.example.advjavaaltcheckpoint_3.dto.employee;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CoordinatesDto {
    @NotNull
    private Double latitude;

    @NotNull
    private Double longitude;
}