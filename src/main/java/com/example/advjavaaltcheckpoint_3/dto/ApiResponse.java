package com.example.advjavaaltcheckpoint_3.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiResponse<T> {
    @NotNull
    private Boolean success;

    private T data;

    private ErrorMessage error;

    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(true, data, null);
    }

    public static <T> ApiResponse<T> failure(ErrorMessage error) {
        return ApiResponse.failure(error, null);
    }

    public static <T> ApiResponse<T> failure(ErrorMessage error, T data) {
        return new ApiResponse<>(false, data, error);
    }
}