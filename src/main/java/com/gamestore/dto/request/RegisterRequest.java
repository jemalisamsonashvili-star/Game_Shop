package com.gamestore.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class RegisterRequest {
    @NotBlank @Size(min = 3, max = 50)
    private String username;

    @NotBlank @Email
    private String email;

    @NotBlank
    @Pattern(regexp = "^(?=.*[A-Z])(?=.*[0-9])(?=.*[!@#$%^&*]).{8,}$",
             message = "Password must be at least 8 chars with 1 uppercase, 1 digit, 1 special char")
    private String password;

    @Size(max = 100)
    private String fullName;
}
