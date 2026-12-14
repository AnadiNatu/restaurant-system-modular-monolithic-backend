package com.example.demo.modules.activity.domain.port;


import com.example.demo.modules.activity.domain.ActivityLog;

import java.time.LocalDateTime;
import java.util.List;

public interface ActivityLogPort {
    ActivityLog save(ActivityLog log);
    List<ActivityLog> findAll();
    List<ActivityLog> findByActor(String email);
    List<ActivityLog> findBetween(LocalDateTime from, LocalDateTime to);
    List<ActivityLog> findByEntityType(String entityType);
}