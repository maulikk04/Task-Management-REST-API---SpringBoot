package com.taskmanager.taskmanager.service;

import com.taskmanager.taskmanager.dto.request.TaskRequest;
import com.taskmanager.taskmanager.model.Task;
import org.springframework.data.domain.Page;

public interface TaskService {


    Task createTask(String projectId, TaskRequest request, String username);
    Page<Task> getTasksByProject(String projectId, int page, int size, String sortBy, String username);
    Task getTaskById(String projectId, String taskId, String username);
    Task updateTask(String projectId, String taskId, TaskRequest request, String username);
    void deleteTask(String projectId, String taskId, String username);
}