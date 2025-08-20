package com.example.service;

import com.example.dto.LoginRequest;
import com.example.dto.RegisterRequest;
import com.example.dto.UserDto;
import com.example.entity.ApiResponse;

import java.security.Principal;

public interface AuthService {
    UserDto getCurrentUserProfile(Principal principal);
    ApiResponse<String> registerUser(RegisterRequest registerRequest);

    ApiResponse<String> loginUser (LoginRequest loginRequest);
}
