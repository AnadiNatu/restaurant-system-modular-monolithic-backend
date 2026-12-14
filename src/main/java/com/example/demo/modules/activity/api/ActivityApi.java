package com.example.demo.modules.activity.api;

import com.example.demo.modules.user.domain.enums.UserRole;
import jakarta.servlet.http.HttpServletRequest;

public interface ActivityApi {
    void log(String actorEmail, UserRole actorRole, String action,
             String entityType, String entityId, String description,
             HttpServletRequest request);
}