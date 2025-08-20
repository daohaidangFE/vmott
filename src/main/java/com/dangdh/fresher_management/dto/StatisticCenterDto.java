package com.dangdh.fresher_management.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class StatisticCenterDto {
    private String centerName;
    private Long count;
}
