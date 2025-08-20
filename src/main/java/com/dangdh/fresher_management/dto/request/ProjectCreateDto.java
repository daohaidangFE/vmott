package com.dangdh.fresher_management.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;
import java.util.Set;

@Getter
@Setter
@Builder
public class ProjectCreateDto {
    @NotBlank(message = "Project code is required.")
    @Size(max = 50, message = "Project code must not exceed 50 characters.")
    private String projectCode;

    @NotBlank(message = "Project name is required.")
    @Size(max = 255)
    private String projectName;

    @NotBlank(message = "Manager name is required.")
    @Size(max = 255)
    private String managerName;
    private LocalDate startDate;
    private LocalDate endDate;

    @NotNull(message = "Center ID is required.")
    private Integer centerId;
    private Set<Integer> languageIds;
}
