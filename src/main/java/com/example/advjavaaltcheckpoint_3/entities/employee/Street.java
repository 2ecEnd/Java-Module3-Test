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
public class Street {
    @Column(nullable = false)
    private Integer number;

    @Column(nullable = false)
    private String name;
}