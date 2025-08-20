package com.dangdh.fresher_management.service.impl;

import com.dangdh.fresher_management.dto.request.ProjectCreateDto;
import com.dangdh.fresher_management.dto.request.ProjectUpdateDto;
import com.dangdh.fresher_management.dto.response.ProjectDto;
import com.dangdh.fresher_management.entity.*;
import com.dangdh.fresher_management.exception.AppException;
import com.dangdh.fresher_management.exception.BadRequestException;
import com.dangdh.fresher_management.exception.ErrorCode;
import com.dangdh.fresher_management.exception.ResourceNotFoundException;
import com.dangdh.fresher_management.mapper.ProjectMapper;
import com.dangdh.fresher_management.repository.*;
import com.dangdh.fresher_management.service.ProjectService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;
    private final CenterRepository centerRepository;
    private final FresherRepository fresherRepository;
    private final ProgrammingLanguageRepository languageRepository;
    private final FresherProjectRepository fresherProjectRepository;
    private final ProjectMapper projectMapper;

    @Override
    @Transactional(readOnly = true)
    public List<ProjectDto> findAll() {
        return projectRepository.findAll().stream()
                .map(projectMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public ProjectDto findById(Integer id) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project", id));
        return projectMapper.toDto(project);
    }

    @Override
    public ProjectDto create(ProjectCreateDto createDto) {
        if (projectRepository.existsByProjectCode(createDto.getProjectCode())) {
            throw new BadRequestException(ErrorCode.PROJECT_CODE_ALREADY_EXISTS, createDto.getProjectCode());
        }

        Project newProject = projectMapper.toEntity(createDto);

        Center center = centerRepository.findById(createDto.getCenterId())
                .orElseThrow(() -> new ResourceNotFoundException("Center", createDto.getCenterId()));
        newProject.setCenter(center);

        if (createDto.getLanguageIds() != null && !createDto.getLanguageIds().isEmpty()) {
            Set<ProgrammingLanguage> languages = languageRepository.findByIdIn(createDto.getLanguageIds());
            newProject.setLanguages(languages);
        }

        Project savedProject = projectRepository.save(newProject);
        return projectMapper.toDto(savedProject);
    }

    @Override
    public ProjectDto update(Integer id, ProjectUpdateDto updateDto) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project", id));

        projectMapper.updateEntity(project, updateDto);

        Center center = centerRepository.findById(updateDto.getCenterId())
                .orElseThrow(() -> new ResourceNotFoundException("Center", updateDto.getCenterId()));
        project.setCenter(center);

        if (updateDto.getLanguageIds() != null) {
            Set<ProgrammingLanguage> languages = languageRepository.findByIdIn(updateDto.getLanguageIds());
            project.setLanguages(languages);
        }

        Project updatedProject = projectRepository.save(project);
        return projectMapper.toDto(updatedProject);
    }

    @Override
    public void delete(Integer id) {
        if (!projectRepository.existsById(id)) {
            throw new ResourceNotFoundException("Project", id);
        }
        projectRepository.deleteById(id);
    }

    @Override
    public void addFresherToProject(Integer projectId, Integer fresherId) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project", projectId));
        Fresher fresher = fresherRepository.findById(fresherId)
                .orElseThrow(() -> new ResourceNotFoundException("Fresher", fresherId));

        FresherProjectId fresherProjectId = new FresherProjectId();
        fresherProjectId.setFresherId(fresherId);
        fresherProjectId.setProjectId(projectId);

        if (fresherProjectRepository.existsById(fresherProjectId)) {
            throw new BadRequestException(ErrorCode.FRESHER_ALREADY_IN_PROJECT);
        }

        FresherProject fresherProject = new FresherProject();
        fresherProject.setId(fresherProjectId);
        fresherProject.setFresher(fresher);
        fresherProject.setProject(project);
        fresherProject.setJoinDate(LocalDate.now());

        fresherProjectRepository.save(fresherProject);
        log.info("Added fresher '{}' to project '{}'", fresher.getFullName(), project.getProjectName());
    }

    @Override
    public void removeFresherFromProject(Integer projectId, Integer fresherId) {
        FresherProjectId fresherProjectId = new FresherProjectId();
        fresherProjectId.setFresherId(fresherId);
        fresherProjectId.setProjectId(projectId);

        FresherProject fresherProject = fresherProjectRepository.findById(fresherProjectId)
                .orElseThrow(() -> new AppException(ErrorCode.FRESHER_NOT_IN_PROJECT));

        fresherProjectRepository.delete(fresherProject);
        log.info("Removed fresher '{}' from project '{}'", fresherProject.getFresher().getFullName(), fresherProject.getProject().getProjectName());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProjectDto> findProjectsByFresherId(Integer fresherId) {
        if (!fresherRepository.existsById(fresherId)) {
            throw new ResourceNotFoundException("Fresher", fresherId);
        }
        List<Project> projects = fresherProjectRepository.findProjectsByFresherId(fresherId);
        return projects.stream().map(projectMapper::toDto).collect(Collectors.toList());
    }
}
