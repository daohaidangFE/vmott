package com.dangdh.fresher_management.service.impl;

import com.dangdh.fresher_management.dto.request.FresherCreateDto;
import com.dangdh.fresher_management.dto.request.FresherUpdateDto;
import com.dangdh.fresher_management.dto.response.FresherDto;
import com.dangdh.fresher_management.entity.Center;
import com.dangdh.fresher_management.entity.Fresher;
import com.dangdh.fresher_management.entity.ProgrammingLanguage;
import com.dangdh.fresher_management.exception.BadRequestException;
import com.dangdh.fresher_management.exception.ErrorCode;
import com.dangdh.fresher_management.exception.ResourceNotFoundException;
import com.dangdh.fresher_management.mapper.FresherMapper;
import com.dangdh.fresher_management.repository.CenterRepository;
import com.dangdh.fresher_management.repository.FresherRepository;
import com.dangdh.fresher_management.repository.ProgrammingLanguageRepository;
import com.dangdh.fresher_management.service.FresherService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class FresherServiceImpl implements FresherService {

    private final FresherRepository fresherRepository;
    private final CenterRepository centerRepository;
    private final ProgrammingLanguageRepository languageRepository;
    private final FresherMapper fresherMapper;

    @Override
    @Transactional(readOnly = true)
    public List<FresherDto> findAll() {
        return fresherRepository.findAll().stream()
                .map(fresherMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public FresherDto findById(Integer id) {
        Fresher fresher = fresherRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Fresher", id));
        return fresherMapper.toDto(fresher);
    }

    @Override
    public FresherDto create(FresherCreateDto createDto) {
        // Kiểm tra email trùng lặp
        if (fresherRepository.existsByEmail(createDto.getEmail())) {
            throw new BadRequestException(ErrorCode.EMAIL_ALREADY_EXISTS, createDto.getEmail());
        }

        // Dùng mapper để tạo entity cơ bản
        Fresher newFresher = fresherMapper.toEntity(createDto);

        // Xử lý các mối quan hệ
        if (createDto.getCenterId() != null) {
            Center center = centerRepository.findById(createDto.getCenterId())
                    .orElseThrow(() -> new ResourceNotFoundException("Center", createDto.getCenterId()));
            newFresher.setCenter(center);
        }

        if (createDto.getLanguageIds() != null && !createDto.getLanguageIds().isEmpty()) {
            Set<ProgrammingLanguage> languages = languageRepository.findByIdIn(createDto.getLanguageIds());
            newFresher.setLanguages(languages);
        }

        // Lưu và trả về DTO đã được map
        Fresher savedFresher = fresherRepository.save(newFresher);
        return fresherMapper.toDto(savedFresher);
    }

    @Override
    public FresherDto update(Integer id, FresherUpdateDto updateDto) {
        Fresher fresher = fresherRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Fresher", id));

        // Dùng mapper để cập nhật các trường cơ bản
        fresherMapper.updateEntity(fresher, updateDto);

        // Xử lý cập nhật các mối quan hệ
        if (updateDto.getCenterId() != null) {
            Center center = centerRepository.findById(updateDto.getCenterId())
                    .orElseThrow(() -> new ResourceNotFoundException("Center", updateDto.getCenterId()));
            fresher.setCenter(center);
        } else {
            fresher.setCenter(null);
        }

        if (updateDto.getLanguageIds() != null) {
            Set<ProgrammingLanguage> languages = languageRepository.findByIdIn(updateDto.getLanguageIds());
            fresher.setLanguages(languages);
        }

        Fresher updatedFresher = fresherRepository.save(fresher);
        return fresherMapper.toDto(updatedFresher);
    }

    @Override
    public void delete(Integer id) {
        if (!fresherRepository.existsById(id)) {
            throw new ResourceNotFoundException("Fresher", id);
        }
        fresherRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<FresherDto> search(String name, String email, String programmingLanguage) {

        if (name != null && !name.isBlank()) {
            return fresherRepository.findByFullNameContainingIgnoreCase(name).stream()
                    .map(fresherMapper::toDto).collect(Collectors.toList());
        }
        if (email != null && !email.isBlank()) {
            return fresherRepository.findByEmail(email).map(fresherMapper::toDto)
                    .map(Collections::singletonList).orElse(Collections.emptyList());
        }
        if (programmingLanguage != null && !programmingLanguage.isBlank()) {
            return fresherRepository.findByLanguages_NameContainingIgnoreCase(programmingLanguage).stream()
                    .map(fresherMapper::toDto).collect(Collectors.toList());
        }
        return findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public long count() {
        return fresherRepository.count();
    }
}
