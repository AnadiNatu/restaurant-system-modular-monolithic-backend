package com.example.demo.modules.user.api;


import com.example.demo.modules.user.domain.enums.UserRole;

public record NewUserCommand(String fname, String lname, String email,
                             String encodedPassword, String phoneNumber, UserRole role) {}