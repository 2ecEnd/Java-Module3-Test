package com.example.advjavaaltcheckpoint_3.entities.employee;


import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@Embeddable
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Location {
    @Embedded
    @NotNull
    private Street street;

    @Column(nullable = false)
    private String city;

    @Column(nullable = false)
    private String state;

    @Column(nullable = false)
    private String country;

    @Column(nullable = false)
    private String postcode;

    @Embedded
    @NotNull
    private Coordinates coordinates;

    @Embedded
    @NotNull
    private Timezone timezone;
}