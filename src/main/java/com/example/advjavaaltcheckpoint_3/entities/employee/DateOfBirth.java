package com.example.advjavaaltcheckpoint_3.entities.employee;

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
    private LocalDateTime date;
    private Integer age;
}