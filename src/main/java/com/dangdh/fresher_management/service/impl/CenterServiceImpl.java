package com.dangdh.fresher_management.service.impl;

import com.dangdh.fresher_management.dto.request.CenterRequestDto;
import com.dangdh.fresher_management.dto.response.CenterDto;
import com.dangdh.fresher_management.entity.Center;
import com.dangdh.fresher_management.entity.Fresher;
import com.dangdh.fresher_management.exception.BadRequestException;
import com.dangdh.fresher_management.exception.ErrorCode;
import com.dangdh.fresher_management.exception.ResourceNotFoundException;
import com.dangdh.fresher_management.mapper.CenterMapper;
import com.dangdh.fresher_management.repository.CenterRepository;
import com.dangdh.fresher_management.repository.FresherRepository;
import com.dangdh.fresher_management.service.CenterService;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class CenterServiceImpl implements CenterService {

    private final CenterRepository centerRepository;
    private final FresherRepository fresherRepository;
    private final CenterMapper centerMapper;

    @Override
    @Transactional(readOnly = true)
    public List<CenterDto> findAll() {
        return centerRepository.findAll().stream()
                .map(centerMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public CenterDto findById(Integer id) {
        // Tìm center hoặc ném lỗi nếu không tồn tại
        Center center = centerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Center", id));
        return centerMapper.toDto(center);
    }

    @Override
    public CenterDto create(CenterRequestDto requestDto) {
        // Kiểm tra tên trung tâm đã tồn tại chưa
        if (centerRepository.existsByName(requestDto.getName())) {
            throw new BadRequestException(ErrorCode.NAME_ALREADY_EXISTS, requestDto.getName());
        }

        // Tạo entity mới và lưu
        Center newCenter = new Center();
        newCenter.setName(requestDto.getName());
        newCenter.setAddress(requestDto.getAddress());
        Center savedCenter = centerRepository.save(newCenter);

        return centerMapper.toDto(savedCenter);
    }

    @Override
    public CenterDto update(Integer id, CenterRequestDto requestDto) {
        Center center = centerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Center not found with id: " + id));

        // Kiểm tra nếu tên mới đã được sử dụng bởi một center khác
        centerRepository.findByName(requestDto.getName()).ifPresent(existingCenter -> {
            if (!existingCenter.getId().equals(id)) {
                throw new BadRequestException(ErrorCode.NAME_ALREADY_EXISTS, requestDto.getName());
            }
        });

        // Cập nhật thông tin và lưu
        center.setName(requestDto.getName());
        center.setAddress(requestDto.getAddress());
        Center updatedCenter = centerRepository.save(center);

        return centerMapper.toDto(updatedCenter);
    }

    @Override
    public void delete(Integer id) {
        if (!centerRepository.existsById(id)) {
            throw new ResourceNotFoundException("Center", id);
        }
        try {
            centerRepository.deleteById(id);
            // Flush để ép Hibernate thực thi lệnh DELETE ngay lập tức và bắt lỗi nếu có
            centerRepository.flush();
        } catch (DataIntegrityViolationException e) {
            // Ném ra lỗi nghiệp vụ rõ ràng
            throw new BadRequestException(ErrorCode.CENTER_HAS_PROJECTS, id);
        }
    }

    @Override
    public void addFresherToCenter(Integer centerId, Integer fresherId) {
        Center center = centerRepository.findById(centerId)
                .orElseThrow(() -> new ResourceNotFoundException("Center", centerId));
        Fresher fresher = fresherRepository.findById(fresherId)
                .orElseThrow(() -> new ResourceNotFoundException("Center", centerId));

        // Gán fresher vào center và lưu lại
        fresher.setCenter(center);
        fresherRepository.save(fresher);
    }
}
