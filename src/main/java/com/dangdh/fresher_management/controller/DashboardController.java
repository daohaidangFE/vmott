package com.dangdh.fresher_management.controller;

import com.dangdh.fresher_management.dto.StatisticCenterDto;
import com.dangdh.fresher_management.dto.StatisticScoreDto;
import com.dangdh.fresher_management.dto.response.ApiResponse;
import com.dangdh.fresher_management.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/stats/freshers-by-center")
    public ResponseEntity<ApiResponse<List<StatisticCenterDto>>> getStatsByCenter() {
        List<StatisticCenterDto> stats = dashboardService.getFresherCountByCenter();
        ApiResponse<List<StatisticCenterDto>> response = ApiResponse.success(stats, "Statistics by center retrieved successfully.");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/stats/freshers-by-score")
    public ResponseEntity<ApiResponse<List<StatisticScoreDto>>> getStatsByScore() {
        List<StatisticScoreDto> stats = dashboardService.getFresherCountByScoreRange();
        ApiResponse<List<StatisticScoreDto>> response = ApiResponse.success(stats, "Statistics by score range retrieved successfully.");
        return ResponseEntity.ok(response);
    }
}
