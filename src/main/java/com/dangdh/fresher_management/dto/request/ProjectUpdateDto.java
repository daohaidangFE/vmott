package com.dangdh.fresher_management.dto.request;

import com.dangdh.fresher_management.enums.ProjectStatus;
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
public class ProjectUpdateDto {
    @NotBlank(message = "Project name is required.")
    @Size(max = 255)
    private String projectName;

    @NotBlank(message = "Manager name is required.")
    @Size(max = 255)
    private String managerName;
    private LocalDate startDate;
    private LocalDate endDate;

    @NotNull(message = "Project status is required.")
    private ProjectStatus status;
    private Integer centerId;
    private Set<Integer> languageIds;
}
