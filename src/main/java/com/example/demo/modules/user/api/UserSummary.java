package com.example.demo.modules.user.api;

import com.example.demo.modules.user.domain.enums.UserRole;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class UserSummary {
    Long id;
    String fname;
    String lname;
    String email;
    String password;
    String phoneNumber;
    UserRole role;
    Boolean isActive;
}