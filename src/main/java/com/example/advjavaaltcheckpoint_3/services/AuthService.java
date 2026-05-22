package com.example.advjavaaltcheckpoint_3.services;

import com.example.advjavaaltcheckpoint_3.dto.auth.RegisterRequest;

public interface AuthService {
    Boolean register(RegisterRequest request);
}