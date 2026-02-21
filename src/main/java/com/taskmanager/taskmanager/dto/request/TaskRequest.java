package com.taskmanager.taskmanager.dto.request;

import com.taskmanager.taskmanager.model.TaskPriority;
import com.taskmanager.taskmanager.model.TaskStatus;
import jakarta.validation.constraints.NotBlank;

import java.time.Instant;

public record TaskRequest(
        String title,
        String description,
        TaskStatus status,
        TaskPriority priority,
        Instant dueDate
) {
}
