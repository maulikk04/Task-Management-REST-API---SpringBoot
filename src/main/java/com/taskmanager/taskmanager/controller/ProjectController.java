package com.taskmanager.taskmanager.controller;

import com.taskmanager.taskmanager.dto.request.ProjectRequest;
import com.taskmanager.taskmanager.model.Project;
import com.taskmanager.taskmanager.service.ProjectService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
public class ProjectController {
    private final ProjectService projectService;

    @PostMapping
    public ResponseEntity<Project> create(@Valid @RequestBody ProjectRequest request, @AuthenticationPrincipal UserDetails userDetails){
        return ResponseEntity.ok(projectService.createProject(request,userDetails.getUsername()));
    }

    @GetMapping
    public ResponseEntity<List<Project>> getAll(@AuthenticationPrincipal UserDetails userDetails){
        return ResponseEntity.ok(projectService.getMyProjects(userDetails.getUsername()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Project> update(@PathVariable String id,
                                          @Valid @RequestBody ProjectRequest request,
                                          @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(projectService.updateProject(id, request, userDetails.getUsername()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id,
                                       @AuthenticationPrincipal UserDetails userDetails) {
        projectService.deleteProject(id, userDetails.getUsername());
        return ResponseEntity.noContent().build();
    }
}
