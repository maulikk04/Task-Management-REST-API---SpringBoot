package com.taskmanager.taskmanager.dto.response;

import java.util.List;

public record JwtResponse(
        String token,
        String username,
        String email,
        List<String> roles
) {
}
