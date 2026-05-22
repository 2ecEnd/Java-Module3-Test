package com.example.advjavaaltcheckpoint_3.entities.employee;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

@Getter
@Setter
@Embeddable
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Coordinates {
    @Column(nullable = false)
    private Double latitude;

    @Column(nullable = false)
    private Double longitude;
}