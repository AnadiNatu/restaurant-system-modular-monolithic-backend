package com.example.demo.modules.activity.api;

import java.time.LocalDateTime;

public record ActivityLogDto(Long id, String actorEmail, String actorRole, String action,
                             String entityType, String entityId, String description,
                             String ipAddress, LocalDateTime timestamp) {}

