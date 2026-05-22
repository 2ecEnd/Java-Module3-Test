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
public class Timezone {
    @Column(name = "tz_offset", nullable = false)
    private String offset;

    @Column(nullable = false)
    private String description;
}