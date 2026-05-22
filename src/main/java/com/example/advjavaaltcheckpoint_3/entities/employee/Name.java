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
public class Name {
    @Column(nullable = false, unique = true)
    private String title;

    @Column(nullable = false, unique = true)
    private String first;

    @Column(nullable = false, unique = true)
    private String last;
}