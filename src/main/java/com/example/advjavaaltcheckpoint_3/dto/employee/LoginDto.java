package com.example.advjavaaltcheckpoint_3.dto.employee;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginDto {
    @NotNull
    private UUID uuid;

    @NotBlank
    private String username;

    @NotBlank
    private String password;

    @NotBlank
    private String salt;

    @NotBlank
    private String md5;

    @NotBlank
    private String sha1;

    @NotBlank
    private String sha256;
}