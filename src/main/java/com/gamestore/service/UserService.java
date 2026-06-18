package com.gamestore.service;

import com.gamestore.dto.request.ChangePasswordRequest;
import com.gamestore.dto.request.UpdateProfileRequest;
import com.gamestore.dto.response.PagedResponse;
import com.gamestore.dto.response.UserResponse;
import org.springframework.data.domain.Pageable;

public interface UserService {
    PagedResponse<UserResponse> findAllUsers(Pageable pageable);
    UserResponse getUserById(Long id);
    UserResponse updateProfile(UpdateProfileRequest request);
    void changePassword(ChangePasswordRequest request);
    void changeRole(Long id, String role);
    void deactivateUser(Long id);
}
