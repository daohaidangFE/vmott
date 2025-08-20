package com.dangdh.fresher_management.controller;

import com.dangdh.fresher_management.dto.request.ProjectCreateDto;
import com.dangdh.fresher_management.dto.request.ProjectUpdateDto;
import com.dangdh.fresher_management.dto.response.ApiResponse;
import com.dangdh.fresher_management.dto.response.ProjectDto;
import com.dangdh.fresher_management.service.ProjectService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;

    @PostMapping
    public ResponseEntity<ApiResponse<ProjectDto>> createProject(@Valid @RequestBody ProjectCreateDto createDto) {
        ProjectDto createdProject = projectService.create(createDto);
        ApiResponse<ProjectDto> response = ApiResponse.success(createdProject, "Project created successfully.");
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ProjectDto>>> getAllProjects() {
        List<ProjectDto> projects = projectService.findAll();
        ApiResponse<List<ProjectDto>> response = ApiResponse.success(projects, "Projects retrieved successfully.");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProjectDto>> getProjectById(@PathVariable Integer id) {
        ProjectDto project = projectService.findById(id);
        ApiResponse<ProjectDto> response = ApiResponse.success(project, "Project retrieved successfully.");
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ProjectDto>> updateProject(@PathVariable Integer id, @Valid @RequestBody ProjectUpdateDto updateDto) {
        ProjectDto updatedProject = projectService.update(id, updateDto);
        ApiResponse<ProjectDto> response = ApiResponse.success(updatedProject, "Project updated successfully.");
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteProject(@PathVariable Integer id) {
        projectService.delete(id);
        ApiResponse<Void> response = ApiResponse.success("Project deleted successfully.");
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{projectId}/freshers/{fresherId}")
    public ResponseEntity<ApiResponse<Void>> addFresherToProject(@PathVariable Integer projectId, @PathVariable Integer fresherId) {
        projectService.addFresherToProject(projectId, fresherId);
        ApiResponse<Void> response = ApiResponse.success("Fresher added to project successfully.");
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{projectId}/freshers/{fresherId}")
    public ResponseEntity<ApiResponse<Void>> removeFresherFromProject(@PathVariable Integer projectId, @PathVariable Integer fresherId) {
        projectService.removeFresherFromProject(projectId, fresherId);
        ApiResponse<Void> response = ApiResponse.success("Fresher removed from project successfully.");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/by-fresher/{fresherId}")
    public ResponseEntity<ApiResponse<List<ProjectDto>>> getProjectsByFresher(@PathVariable Integer fresherId) {
        List<ProjectDto> projects = projectService.findProjectsByFresherId(fresherId);
        ApiResponse<List<ProjectDto>> response = ApiResponse.success(projects, "Projects for the fresher retrieved successfully.");
        return ResponseEntity.ok(response);
    }
}
