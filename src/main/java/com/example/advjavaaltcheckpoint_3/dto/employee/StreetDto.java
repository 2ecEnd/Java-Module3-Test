package com.example.advjavaaltcheckpoint_3.dto.employee;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StreetDto {
    @NotNull
    @Min(0)
    private Integer number;

    @NotBlank
    private String name;
}