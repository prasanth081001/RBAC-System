package com.prasanth.RBAC_System.service.impl;

import com.prasanth.RBAC_System.DTO.AuthResponse;
import com.prasanth.RBAC_System.DTO.LoginRequest;
import com.prasanth.RBAC_System.DTO.RegisterRequest;
import com.prasanth.RBAC_System.Entity.RefreshToken;
import com.prasanth.RBAC_System.Entity.RoleEntity;
import com.prasanth.RBAC_System.Entity.User;
import com.prasanth.RBAC_System.Jwt.JwtService;
import com.prasanth.RBAC_System.Repository.RoleRepository;
import com.prasanth.RBAC_System.Repository.UserRepository;
import com.prasanth.RBAC_System.service.AuthService;
import com.prasanth.RBAC_System.service.LoginHistoryService;
import com.prasanth.RBAC_System.service.RefreshTokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final LoginHistoryService loginHistoryService;
    private final RefreshTokenService refreshTokenService;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    @Override
    public AuthResponse register(RegisterRequest request) {

        if(userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        RoleEntity userRole = roleRepository.findByRoleName("USER")
                .orElseThrow(() ->
                        new RuntimeException("USER role not found"));

        User user = User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .active(true)
                .accountLocked(false)
                .createdAt(LocalDateTime.now())
                .roles(Set.of(userRole))
                .build();

        userRepository.save(user);

        String token =
                jwtService.generateToken(
                        user.getUsername());

        return AuthResponse.builder()
                .username(user.getUsername())
                .accessToken(token)
                .message("User Registered Successfully")
                .build();
    }

    @Override
    public AuthResponse login(LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()));

        User user =
                userRepository.findByUsername(
                                request.getUsername())
                        .orElseThrow();
        loginHistoryService.saveLoginHistory(user.getUsername(),
                "SUCCESS","127.0.01");

        String accessToken =
                jwtService.generateToken(
                        user.getUsername());
        String refreshToken=refreshTokenService.createRefreshToken(user);

        return AuthResponse.builder()
                .username(user.getUsername())
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .message("Login Successful")
                .build();
    }
    public AuthResponse refreshToken(String refreshToken) {

        RefreshToken token =
                refreshTokenService.validateRefreshToken(refreshToken);

        String accessToken =
                jwtService.generateToken(
                        token.getUser().getUsername());

        return AuthResponse.builder()
                .username(token.getUser().getUsername())
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .message("New Access Token Generated")
                .build();
    }
}
