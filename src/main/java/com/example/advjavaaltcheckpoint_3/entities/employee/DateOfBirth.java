package com.example.advjavaaltcheckpoint_3.entities.employee;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Embeddable
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DateOfBirth {
    @Column(nullable = false)
    private LocalDateTime date;

    @Column(nullable = false)
    private Integer age;
}