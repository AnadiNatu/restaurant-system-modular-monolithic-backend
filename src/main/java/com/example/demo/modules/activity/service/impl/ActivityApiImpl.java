package com.example.demo.modules.activity.service.impl;

import com.example.demo.modules.activity.api.ActivityApi;
import com.example.demo.modules.activity.service.ActivityLogService;
import com.example.demo.modules.user.domain.enums.UserRole;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
class ActivityApiImpl implements ActivityApi {

    private final ActivityLogService activityLogService;

    @Override
    public void log(String actorEmail, UserRole actorRole, String action,
                    String entityType, String entityId, String description,
                    HttpServletRequest request) {
        activityLogService.log(actorEmail, actorRole, action, entityType, entityId, description, request);
    }
}