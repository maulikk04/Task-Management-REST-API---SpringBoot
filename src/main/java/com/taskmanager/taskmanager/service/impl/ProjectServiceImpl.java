package com.taskmanager.taskmanager.service.impl;

import com.taskmanager.taskmanager.dto.request.ProjectRequest;
import com.taskmanager.taskmanager.exception.UnauthorizedException;
import com.taskmanager.taskmanager.model.Project;
import com.taskmanager.taskmanager.repository.ProjectRepository;
import com.taskmanager.taskmanager.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectServiceImpl implements ProjectService {
    private final ProjectRepository projectRepository;

    @Override
    public Project createProject(ProjectRequest request , String username){
        Project project = Project.builder()
                .name(request.name())
                .description(request.description())
                .owner(username)
                .build();
        return projectRepository.save(project);
    }

    @Override
    public List<Project> getMyProjects(String username) {
        return projectRepository.findByOwner(username);
    }

    @Override
    public Project updateProject(String id, ProjectRequest request, String username){
        Project project = projectRepository.findById(id).orElseThrow(()->new RuntimeException("Project not Found"));
        if (project.getOwner() != null && !project.getOwner().equalsIgnoreCase(username)) {
            throw new UnauthorizedException("You are not authorized to update this project");
        }
        project.setName(request.name());
        project.setDescription(request.description());
        return projectRepository.save(project);

    }

    @Override
    public void deleteProject(String id, String username){
        Project project = projectRepository.findById(id).orElseThrow(()->new RuntimeException("Project not found"));
        if (project.getOwner() != null && !project.getOwner().equalsIgnoreCase(username)) {
            throw new UnauthorizedException("You are not authorized to delete this project");
        }
        projectRepository.delete(project);
    }

}
