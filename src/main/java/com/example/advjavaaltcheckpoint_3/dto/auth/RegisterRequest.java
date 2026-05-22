package com.example.advjavaaltcheckpoint_3.dto.auth;

import com.example.advjavaaltcheckpoint_3.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterRequest {
    private String name;
    private String password;
    private Role role;
}