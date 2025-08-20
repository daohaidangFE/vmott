package com.dangdh.fresher_management.mapper;

import com.dangdh.fresher_management.dto.response.CenterDto;
import com.dangdh.fresher_management.entity.Center;
import org.springframework.stereotype.Component;

@Component
public class CenterMapper {

    public CenterDto toDto(Center center) {
        if (center == null) {
            return null;
        }

        return CenterDto.builder()
                .id(center.getId())
                .name(center.getName())
                .address(center.getAddress())
                .build();
    }
}