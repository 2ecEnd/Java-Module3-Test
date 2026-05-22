package com.example.advjavaaltcheckpoint_3.dto.employee;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LocationDto {
    @NotNull
    private StreetDto street;

    @NotBlank
    private String city;

    @NotBlank
    private String state;

    @NotBlank
    private String country;

    @NotBlank
    private String postcode;

    @NotNull
    private CoordinatesDto coordinates;

    @NotNull
    private TimezoneDto timezone;
}