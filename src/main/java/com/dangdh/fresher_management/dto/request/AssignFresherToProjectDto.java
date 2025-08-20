package com.dangdh.fresher_management.dto.request;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class AssignFresherToProjectDto {
    private Integer fresherId;
    private Integer projectId;
}
