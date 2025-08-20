package com.dangdh.fresher_management.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class CenterDto {
    private Integer id;
    private String name;
    private String address;
}
