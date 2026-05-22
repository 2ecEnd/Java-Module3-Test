package com.example.advjavaaltcheckpoint_3.entities.employee;


import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;
import lombok.*;

@Getter
@Setter
@Embeddable
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Location {
    @Embedded
    private Street street;

    private String city;

    private String state;

    private String country;

    private String postcode;

    @Embedded
    private Coordinates coordinates;

    @Embedded
    private Timezone timezone;
}