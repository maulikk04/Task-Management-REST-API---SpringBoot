package com.taskmanager.taskmanager.dto.request;

import jakarta.validation.constraints.NotBlank;

public record ProjectRequest(
        @NotBlank String name,
        String description
) {
}
