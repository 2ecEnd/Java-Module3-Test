package com.example.advjavaaltcheckpoint_3.dto.employee;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NameDto {
    @NotBlank
    private String title;

    @NotBlank
    private String first;

    @NotBlank
    private String last;
}