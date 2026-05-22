package com.example.advjavaaltcheckpoint_3.dto.employee;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DateOfBirthDto {
    @NotNull
    private LocalDateTime date;

    @NotNull
    @Min(0)
    private Integer age;
}