package org.example.taskmgmtapi.dro;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.example.taskmgmtapi.domain.TaskPriority;

public record TaskCreateRequest(

        @NotBlank(message = "Title is mandatory")
        @Size(max = 100, message = "Title must not exceed 100 characters")
        String title,

        @Size(max = 500, message = "Description must not exceed 500 characters")
        String description,

        @NotNull(message = "Priority is required")
        TaskPriority priority
) {
}
