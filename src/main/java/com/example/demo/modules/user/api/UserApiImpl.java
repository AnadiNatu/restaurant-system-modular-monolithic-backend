package com.example.demo.modules.user.api;

import com.example.demo.modules.user.domain.User;
import com.example.demo.modules.user.domain.enums.UserRole;
import com.example.demo.modules.user.domain.port.UserPort;
import com.example.demo.shared.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserApiImpl implements UserApi{

    private final UserPort userPort;

    @Override
    @Transactional(readOnly = true)
    public Optional<UserSummary> findByEmail(String email) {
        return userPort.findByEmail(email).map(this::toSummary);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<UserSummary> findByResetToken(String token) {
        return userPort.findAll().stream()
                .filter(u -> token != null && token.equals(u.getResetToken()))
                .findFirst()
                .map(this::toSummary);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByEmail(String email) {
        return userPort.existsByEmail(email);
    }

    @Override
    @Transactional
    public UserSummary create(NewUserCommand c) {
        User user = User.builder()
                .fname(c.fname())
                .lname(c.lname())
                .email(c.email())
                .password(c.encodedPassword())
                .phoneNumber(c.phoneNumber())
                .role(c.role())
                .isActive(true)
                .build();
        return toSummary(userPort.save(user));
    }

    @Override
    @Transactional
    public void updatePassword(String email, String encodedPassword) {
        User user = userPort.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User", "email", email));
        user.setPassword(encodedPassword);
        user.setResetToken(null);
        userPort.save(user);
    }

    @Override
    @Transactional
    public void updateResetToken(String email, String token) {
        userPort.updateResetToken(email, token);
    }

    @Override
    @Transactional(readOnly = true)
    public long countByRole(UserRole role) {
        return userPort.findByRole(role.name()).size();
    }

    private UserSummary toSummary(User u) {
        return UserSummary.builder()
                .id(u.getId())
                .fname(u.getFname())
                .lname(u.getLname())
                .email(u.getEmail())
                .password(u.getPassword())
                .phoneNumber(u.getPhoneNumber())
                .role(u.getRole())
                .isActive(u.getIsActive())
                .build();
    }

}