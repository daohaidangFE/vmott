package com.dangdh.fresher_management.service;

import com.dangdh.fresher_management.dto.request.FresherCreateDto;
import com.dangdh.fresher_management.dto.request.FresherUpdateDto;
import com.dangdh.fresher_management.dto.response.FresherDto;
import com.dangdh.fresher_management.entity.Fresher;
import com.dangdh.fresher_management.repository.FresherRepository;

import java.util.List;

public interface FresherService {

    List<FresherDto> findAll();

    FresherDto findById(Integer id);

    FresherDto create(FresherCreateDto createDto);

    FresherDto update(Integer id, FresherUpdateDto updateDto);

    void delete(Integer id);

    List<FresherDto> search(String name, String email, String programmingLanguage);

    long count();
}
