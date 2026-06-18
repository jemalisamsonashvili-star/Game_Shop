package com.gamestore.service;

import com.gamestore.dto.request.LoginRequest;
import com.gamestore.dto.request.RefreshTokenRequest;
import com.gamestore.dto.request.RegisterRequest;
import com.gamestore.dto.response.AuthResponse;
import com.gamestore.dto.response.UserResponse;

public interface AuthService {
    AuthResponse login(LoginRequest request);
    UserResponse register(RegisterRequest request);
    AuthResponse refresh(RefreshTokenRequest request);
    void logout(String token);
    UserResponse getCurrentUser();
}
