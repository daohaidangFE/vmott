package com.dangdh.fresher_management.service;

import com.dangdh.fresher_management.dto.request.CenterRequestDto;
import com.dangdh.fresher_management.dto.response.CenterDto;
import com.dangdh.fresher_management.entity.Center;
import com.dangdh.fresher_management.repository.CenterRepository;
import java.util.List;

public interface CenterService {
    List<CenterDto> findAll();
    CenterDto findById(Integer id);
    CenterDto create(CenterRequestDto requestDto);
    CenterDto update(Integer id, CenterRequestDto requestDto);
    void delete(Integer id);

    void addFresherToCenter(Integer centerId, Integer fresherId);
}

