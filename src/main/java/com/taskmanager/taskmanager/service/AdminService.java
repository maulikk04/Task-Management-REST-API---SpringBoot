package com.taskmanager.taskmanager.service;

import com.taskmanager.taskmanager.model.Project;
import com.taskmanager.taskmanager.model.User;
import org.springframework.data.domain.Page;

public interface AdminService {
    Page<User> getAllUsers(int page, int size);
    Page<Project> getAllProjects(int page, int size);
}
