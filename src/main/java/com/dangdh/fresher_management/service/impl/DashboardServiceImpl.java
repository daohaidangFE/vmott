package com.dangdh.fresher_management.service.impl;

import com.dangdh.fresher_management.dto.StatisticCenterDto;
import com.dangdh.fresher_management.dto.StatisticScoreDto;
import com.dangdh.fresher_management.repository.FresherRepository;
import com.dangdh.fresher_management.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {

    private final FresherRepository fresherRepository;

    @Override
    public List<StatisticCenterDto> getFresherCountByCenter() {
        // Chuyển đổi kết quả từ List<Object[]> sang List<StatisticCenterDto>
        return fresherRepository.countFreshersByCenter().stream()
                .map(result -> new StatisticCenterDto(
                        (String) result[0], // Tên trung tâm
                        ((Number) result[1]).longValue()      // Số lượng
                ))
                .collect(Collectors.toList());
    }

    @Override
    public List<StatisticScoreDto> getFresherCountByScoreRange() {
        return fresherRepository.countFreshersByScoreRange().stream()
                .map(record -> new StatisticScoreDto(
                        (String) record[0],
                        ((Number) record[1]).longValue()
                ))
                .collect(Collectors.toList());
    }
}