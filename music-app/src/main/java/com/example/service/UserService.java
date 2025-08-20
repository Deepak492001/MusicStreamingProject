package com.example.service;

import com.example.dto.LoginRequest;
import com.example.dto.RegisterRequest;
import com.example.entity.ApiResponse;
import com.example.entity.User;

import java.security.Principal;

public interface UserService {
    User getCurrentUser(Principal principal);
}
