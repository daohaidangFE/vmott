package com.dangdh.fresher_management.dto.response;

import com.dangdh.fresher_management.dto.ProgrammingLanguageDto;
import com.dangdh.fresher_management.enums.ProjectStatus;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;
import java.util.Set;

@Getter
@Setter
@Builder
public class ProjectDto {
    private Integer id;
    private String projectCode;
    private String projectName;
    private String managerName;
    private LocalDate startDate;
    private LocalDate endDate;
    private ProjectStatus status;
    private CenterDto center;
    private Set<ProgrammingLanguageDto> languages;
}
