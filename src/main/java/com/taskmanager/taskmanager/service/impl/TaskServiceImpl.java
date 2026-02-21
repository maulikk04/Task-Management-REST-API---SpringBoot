package com.taskmanager.taskmanager.service.impl;

import com.taskmanager.taskmanager.dto.request.TaskRequest;
import com.taskmanager.taskmanager.exception.ResourceNotFoundException;
import com.taskmanager.taskmanager.exception.UnauthorizedException;
import com.taskmanager.taskmanager.model.Project;
import com.taskmanager.taskmanager.model.Task;
import com.taskmanager.taskmanager.model.TaskPriority;
import com.taskmanager.taskmanager.model.TaskStatus;
import com.taskmanager.taskmanager.repository.ProjectRepository;
import com.taskmanager.taskmanager.repository.TaskRepository;
import com.taskmanager.taskmanager.service.TaskService; // Import the Interface
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable; // Use Pageable interface
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;

    private Project validateProjectAndOwnership(String projectId, String username) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found with id: " + projectId));

        if (!project.getOwner().equalsIgnoreCase(username)) {
            throw new UnauthorizedException("Access Denied: You do not own this project.");
        }
        return project;
    }

    private Task validateTaskBelongsToProject(String taskId, String projectId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + taskId));

        if (!task.getProjectId().equals(projectId)) {
            // Alternatively, throw a ResourceNotFoundException to hide the task's existence completely
            throw new RuntimeException("URL Mismatch: Task " + taskId + " does not belong to Project " + projectId);
        }
        return task;
    }

    @Override
    public Task createTask(String projectId, TaskRequest request, String username) {
        validateProjectAndOwnership(projectId, username);

        Task task = Task.builder()
                .projectId(projectId)
                .title(request.title())
                .description(request.description())
                // FIX 2: Added null checks to prevent crashes if JSON is missing these fields
                .status(request.status() != null ? request.status() : TaskStatus.TODO)
                .priority(request.priority() != null ? request.priority() : TaskPriority.LOW)
                .dueDate(request.dueDate())
                .build();

        return taskRepository.save(task);
    }

    @Override
    public Page<Task> getTasksByProject(String projectId, int page, int size, String sortBy, String username) {
        validateProjectAndOwnership(projectId, username);

        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).descending());

        return taskRepository.findByProjectId(projectId, pageable);
    }

    @Override
    public Task getTaskById(String projectId, String taskId, String username) {
        validateProjectAndOwnership(projectId, username);
        return taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + taskId));
    }

    @Override
    public Task updateTask(String projectId, String taskId, TaskRequest request, String username) {
        validateProjectAndOwnership(projectId, username);
        Task task = validateTaskBelongsToProject(taskId, projectId);

        if (request.title() != null && !request.title().trim().isEmpty()) {
            task.setTitle(request.title());
        }
        if (request.description() != null) {
            task.setDescription(request.description());
        }
        if (request.status() != null) {
            task.setStatus(request.status());
        }
        if (request.priority() != null) {
            task.setPriority(request.priority());
        }
        if (request.dueDate() != null) {
            task.setDueDate(request.dueDate());
        }

        return taskRepository.save(task);
    }

    @Override
    public void deleteTask(String projectId, String taskId, String username) {
        validateProjectAndOwnership(projectId, username);
        Task task = validateTaskBelongsToProject(taskId, projectId);

        taskRepository.delete(task);
    }
}