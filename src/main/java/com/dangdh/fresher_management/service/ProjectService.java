package com.dangdh.fresher_management.service;

import com.dangdh.fresher_management.dto.request.ProjectCreateDto;
import com.dangdh.fresher_management.dto.request.ProjectUpdateDto;
import com.dangdh.fresher_management.dto.response.ProjectDto;
import java.util.List;

public interface ProjectService {
    List<ProjectDto> findAll();
    ProjectDto findById(Integer id);
    ProjectDto create(ProjectCreateDto createDto);
    ProjectDto update(Integer id, ProjectUpdateDto updateDto);
    void delete(Integer id);

    void addFresherToProject(Integer projectId, Integer fresherId);

    void removeFresherFromProject(Integer projectId, Integer fresherId);

    List<ProjectDto> findProjectsByFresherId(Integer fresherId);
}