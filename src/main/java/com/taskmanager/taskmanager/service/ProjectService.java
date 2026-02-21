package com.taskmanager.taskmanager.service;

import com.taskmanager.taskmanager.dto.request.ProjectRequest;
import com.taskmanager.taskmanager.model.Project;

import java.util.List;

public interface ProjectService {
    Project createProject(ProjectRequest request, String username);
    List<Project> getMyProjects(String username);
    Project updateProject(String id, ProjectRequest request, String username);
    void deleteProject(String id, String Project);


}
