package com.gamestore.dto.response;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class ApiResponse {
    @Builder.Default
    private LocalDateTime timestamp = LocalDateTime.now();
    private int status;
    private String message;

    public static ApiResponse success(String message) {
        return ApiResponse.builder().status(200).message(message).build();
    }
}
