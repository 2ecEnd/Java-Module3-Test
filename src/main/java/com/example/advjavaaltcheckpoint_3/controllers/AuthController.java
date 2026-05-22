package com.example.advjavaaltcheckpoint_3.controllers;

import com.example.advjavaaltcheckpoint_3.dto.auth.RegisterRequest;
import com.example.advjavaaltcheckpoint_3.dto.employee.ApiResponse;
import com.example.advjavaaltcheckpoint_3.services.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<Boolean>> register(@RequestBody RegisterRequest request){
        authService.register(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(null));
    }
}