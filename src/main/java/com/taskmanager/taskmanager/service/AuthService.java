package com.taskmanager.taskmanager.service;

import com.taskmanager.taskmanager.dto.request.LoginRequest;
import com.taskmanager.taskmanager.dto.request.SignupRequest;
import com.taskmanager.taskmanager.dto.response.JwtResponse;

public interface AuthService {
    String registerUser(SignupRequest signupRequest);
    JwtResponse authenticateUser(LoginRequest loginRequest);
}
