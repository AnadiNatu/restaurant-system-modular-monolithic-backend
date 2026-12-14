package com.example.demo.modules.user.api;

import com.example.demo.modules.user.domain.enums.UserRole;

import java.util.Optional;

public interface UserApi {
    Optional<UserSummary> findByEmail(String email);
    Optional<UserSummary> findByResetToken(String token);
    boolean existsByEmail(String email);
    UserSummary create(NewUserCommand command);
    void updatePassword(String email, String encodedPassword);
    void updateResetToken(String email, String token);
    long countByRole(UserRole role);
}