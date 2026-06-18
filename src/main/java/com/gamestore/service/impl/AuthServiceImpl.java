package com.gamestore.service.impl;

import com.gamestore.dto.request.LoginRequest;
import com.gamestore.dto.request.RefreshTokenRequest;
import com.gamestore.dto.request.RegisterRequest;
import com.gamestore.dto.response.AuthResponse;
import com.gamestore.dto.response.UserResponse;
import com.gamestore.entity.Cart;
import com.gamestore.entity.User;
import com.gamestore.exception.BadRequestException;
import com.gamestore.exception.DuplicateResourceException;
import com.gamestore.mapper.UserMapper;
import com.gamestore.repository.CartRepository;
import com.gamestore.repository.UserRepository;
import com.gamestore.security.JwtTokenProvider;
import com.gamestore.security.SecurityUtils;
import com.gamestore.security.TokenBlacklist;
import com.gamestore.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final CartRepository cartRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider tokenProvider;
    private final TokenBlacklist tokenBlacklist;
    private final SecurityUtils securityUtils;

    @Override
    @Transactional
    public UserResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Email already in use");
        }
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new DuplicateResourceException("Username already in use");
        }

        User user = userMapper.toEntity(request);
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        user = userRepository.save(user);

        // Create an empty cart for the new user
        Cart cart = new Cart();
        cart.setUser(user);
        cartRepository.save(cart);

        return userMapper.toResponse(user);
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        String accessToken = tokenProvider.generateAccessToken(authentication);
        String refreshToken = tokenProvider.generateRefreshToken(request.getEmail());

        return AuthResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .expiresIn(tokenProvider.getAccessTokenExpirationMs() / 1000)
                .build();
    }

    @Override
    public AuthResponse refresh(RefreshTokenRequest request) {
        String token = request.getRefreshToken();
        if (!tokenProvider.validateToken(token) || tokenBlacklist.isBlacklisted(token)) {
            throw new BadRequestException("Invalid refresh token");
        }

        String email = tokenProvider.getEmailFromToken(token);
        String newAccessToken = tokenProvider.generateAccessToken(email);

        return AuthResponse.builder()
                .accessToken(newAccessToken)
                .refreshToken(token)
                .expiresIn(tokenProvider.getAccessTokenExpirationMs() / 1000)
                .build();
    }

    @Override
    public void logout(String token) {
        tokenBlacklist.blacklist(token);
    }

    @Override
    public UserResponse getCurrentUser() {
        return userMapper.toResponse(securityUtils.getCurrentUser());
    }
}
