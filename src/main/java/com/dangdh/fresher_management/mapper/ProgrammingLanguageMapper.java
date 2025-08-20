package com.dangdh.fresher_management.mapper;

import com.dangdh.fresher_management.dto.ProgrammingLanguageDto;
import com.dangdh.fresher_management.entity.ProgrammingLanguage;
import org.springframework.stereotype.Component;

@Component
public class ProgrammingLanguageMapper {

    public ProgrammingLanguageDto toDto(ProgrammingLanguage language) {
        if (language == null) {
            return null;
        }

        return ProgrammingLanguageDto.builder()
                .id(language.getId())
                .name(language.getName())
                .build();
    }
}