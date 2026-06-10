package com.prasanth.RBAC_System.service;

import com.prasanth.RBAC_System.DTO.AuthResponse;
import com.prasanth.RBAC_System.DTO.LoginRequest;
import com.prasanth.RBAC_System.DTO.RegisterRequest;

public interface AuthService {

    AuthResponse register(RegisterRequest request);
    AuthResponse login(LoginRequest request);
    AuthResponse refreshToken(String refreshToken);
}
