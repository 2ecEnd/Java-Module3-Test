package com.example.advjavaaltcheckpoint_3.dto.random_user;

import lombok.Data;

import java.util.List;

@Data
public class RandomUserResponse {
    private List<RandomUserDto> results;
}