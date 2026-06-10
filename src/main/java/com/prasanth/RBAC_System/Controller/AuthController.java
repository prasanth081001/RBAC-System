package com.prasanth.RBAC_System.Controller;

import com.prasanth.RBAC_System.DTO.AuthResponse;
import com.prasanth.RBAC_System.DTO.LoginRequest;
import com.prasanth.RBAC_System.DTO.RefreshTokenRequest;
import com.prasanth.RBAC_System.DTO.RegisterRequest;
import com.prasanth.RBAC_System.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public AuthResponse register(
            @Valid
            @RequestBody RegisterRequest request) {

        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(
            @Valid
            @RequestBody LoginRequest request) {

        return authService.login(request);
    }
    @PostMapping("/refresh")
    public AuthResponse refreshToken(
            @RequestBody RefreshTokenRequest request) {

        return authService.refreshToken(
                request.getRefreshToken());
    }
}

