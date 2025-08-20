package com.dangdh.fresher_management.mapper;

import com.dangdh.fresher_management.dto.request.ProjectCreateDto;
import com.dangdh.fresher_management.dto.request.ProjectUpdateDto;
import com.dangdh.fresher_management.dto.response.ProjectDto;
import com.dangdh.fresher_management.entity.Project;
import com.dangdh.fresher_management.enums.ProjectStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class ProjectMapper {

    private final CenterMapper centerMapper;
    private final ProgrammingLanguageMapper languageMapper;

    public ProjectDto toDto(Project project) {
        if (project == null) {
            return null;
        }

        return ProjectDto.builder()
                .id(project.getId())
                .projectCode(project.getProjectCode())
                .projectName(project.getProjectName())
                .managerName(project.getManagerName())
                .startDate(project.getStartDate())
                .endDate(project.getEndDate())
                .status(project.getStatus())
                .center(centerMapper.toDto(project.getCenter()))
                .languages(project.getLanguages().stream()
                        .map(languageMapper::toDto)
                        .collect(Collectors.toSet()))
                .build();
    }

    public Project toEntity(ProjectCreateDto createDto) {
        if (createDto == null) {
            return null;
        }
        Project project = new Project();
        project.setProjectCode(createDto.getProjectCode());
        project.setProjectName(createDto.getProjectName());
        project.setManagerName(createDto.getManagerName());
        project.setStartDate(createDto.getStartDate());
        project.setEndDate(createDto.getEndDate());
        project.setStatus(ProjectStatus.not_started);
        return project;
    }

    public void updateEntity(Project project, ProjectUpdateDto updateDto) {
        if (project == null || updateDto == null) {
            return;
        }
        project.setProjectName(updateDto.getProjectName());
        project.setManagerName(updateDto.getManagerName());
        project.setStartDate(updateDto.getStartDate());
        project.setEndDate(updateDto.getEndDate());
        project.setStatus(updateDto.getStatus());
    }
}
