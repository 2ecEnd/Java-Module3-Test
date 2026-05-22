package com.example.advjavaaltcheckpoint_3.entities.employee;

import jakarta.persistence.Embeddable;
import lombok.*;

@Getter
@Setter
@Embeddable
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Street {
    private Integer number;
    private String name;
}