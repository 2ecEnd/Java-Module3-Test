package com.example.advjavaaltcheckpoint_3.dto;

import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DateOfBirthDto {

    private LocalDateTime date;

    private Integer age;
}