package com.dangdh.fresher_management.service;

import com.dangdh.fresher_management.dto.StatisticCenterDto;
import com.dangdh.fresher_management.dto.StatisticScoreDto;

import java.util.List;

public interface DashboardService {

    List<StatisticCenterDto> getFresherCountByCenter();

    List<StatisticScoreDto> getFresherCountByScoreRange();
}
