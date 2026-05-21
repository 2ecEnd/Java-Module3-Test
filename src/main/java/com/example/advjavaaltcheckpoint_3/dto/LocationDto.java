package com.example.advjavaaltcheckpoint_3.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LocationDto {
    private StreetDto street;

    private String city;

    private String state;

    private String country;

    private String postcode;

    private CoordinatesDto coordinates;

    private TimezoneDto timezone;
}