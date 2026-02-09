package org.example.taskmgmtapi.dro;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.example.taskmgmtapi.domain.TaskPriority;
import org.example.taskmgmtapi.domain.TaskStatus;

public record TaskUpdateRequest(

        @NotBlank(message = "Title is mandatory")
        @Size(max = 100)
        String title,

        @Size(max = 500)
        String description,

        @NotNull(message = "Status is required")
        TaskStatus status,

        @NotNull(message = "Priority is required")
        TaskPriority priority
) {}