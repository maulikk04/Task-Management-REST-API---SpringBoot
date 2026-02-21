package com.taskmanager.taskmanager.controller;

import com.taskmanager.taskmanager.dto.request.TaskRequest;
import com.taskmanager.taskmanager.model.Task;
import com.taskmanager.taskmanager.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/projects/{projectId}/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    public ResponseEntity<Task> createTask(
            @PathVariable String projectId,
            @Valid @RequestBody TaskRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {

        return ResponseEntity.ok(taskService.createTask(projectId, request, userDetails.getUsername()));
    }

    @GetMapping
    public ResponseEntity<Page<Task>> getTasks(
            @PathVariable String projectId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @AuthenticationPrincipal UserDetails userDetails) {

        return ResponseEntity.ok(taskService.getTasksByProject(projectId, page, size, sortBy, userDetails.getUsername()));
    }

    @GetMapping("/{taskId}")
    public ResponseEntity<Task> getTaskById(
            @PathVariable String projectId,
            @PathVariable String taskId,
            @AuthenticationPrincipal UserDetails userDetails) {

        return ResponseEntity.ok(taskService.getTaskById(projectId,taskId,userDetails.getUsername()));
    }

    @PutMapping("/{taskId}")
    public ResponseEntity<Task> updateTask(
            @PathVariable String projectId,
            @PathVariable String taskId,
            @Valid @RequestBody TaskRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {

        return ResponseEntity.ok(taskService.updateTask(projectId, taskId, request, userDetails.getUsername()));
    }

    @DeleteMapping("/{taskId}")
    public ResponseEntity<String> deleteTask(
            @PathVariable String projectId,
            @PathVariable String taskId,
            @AuthenticationPrincipal UserDetails userDetails) {

        taskService.deleteTask(projectId, taskId, userDetails.getUsername());
        return ResponseEntity.ok("Task deleted successfully");
    }
}