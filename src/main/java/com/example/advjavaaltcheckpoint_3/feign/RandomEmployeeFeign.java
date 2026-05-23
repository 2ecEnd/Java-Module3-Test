package com.example.advjavaaltcheckpoint_3.feign;

import com.example.advjavaaltcheckpoint_3.dto.random_user.RandomUserResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(
        url = "https://randomuser.me/api",
        name = "RandomUserFeign"
)
public interface RandomEmployeeFeign {
    @GetMapping
    RandomUserResponse getRandomUser();
}