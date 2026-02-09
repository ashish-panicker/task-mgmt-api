package org.example.taskmgmtapi.dro;

import org.example.taskmgmtapi.domain.TaskPriority;
import org.example.taskmgmtapi.domain.TaskStatus;

import java.time.LocalDateTime;

public record TaskResponse(
        Long id,
        String title,
        String description,
        TaskStatus status,
        TaskPriority priority,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
