package com.example.demo.modules.auth.service;


import com.example.demo.modules.auth.dto.AuthDto;

public interface AuthService {
    AuthDto.AuthResponse register(AuthDto.RegisterRequest request);
    AuthDto.AuthResponse login(AuthDto.LoginRequest request);
    void forgotPassword(AuthDto.ForgotPasswordRequest request);
    void resetPassword(AuthDto.ResetPasswordRequest request);
    void changePassword(String email, AuthDto.ChangePasswordRequest request);
    AuthDto.AuthResponse refreshToken(String refreshToken);
}
