package com.dangdh.fresher_management.controller;

import com.dangdh.fresher_management.dto.ProgrammingLanguageDto;
import com.dangdh.fresher_management.dto.response.ApiResponse;
import com.dangdh.fresher_management.mapper.ProgrammingLanguageMapper;
import com.dangdh.fresher_management.repository.ProgrammingLanguageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/programming-languages")
@RequiredArgsConstructor
public class ProgrammingLanguageController {
    private final ProgrammingLanguageRepository languageRepository;
    private final ProgrammingLanguageMapper languageMapper;

    @GetMapping
    public ResponseEntity<ApiResponse<List<ProgrammingLanguageDto>>> getAll() {
        List<ProgrammingLanguageDto> languages = languageRepository.findAll().stream()
                .map(languageMapper::toDto).collect(Collectors.toList());
        return ResponseEntity.ok(ApiResponse.success(languages, "Languages retrieved"));
    }
}
