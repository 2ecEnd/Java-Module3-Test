package com.example.advjavaaltcheckpoint_3.dto.employee;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NameDto {
    private String title;
    private String first;
    private String last;
}