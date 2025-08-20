package com.dangdh.fresher_management.controller;


import com.dangdh.fresher_management.dto.request.CenterRequestDto;
import com.dangdh.fresher_management.dto.response.ApiResponse;
import com.dangdh.fresher_management.dto.response.CenterDto;
import com.dangdh.fresher_management.entity.Center;
import com.dangdh.fresher_management.service.CenterService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/centers")
@RequiredArgsConstructor
public class CenterController {

    private final CenterService centerService;

    @PostMapping
    public ResponseEntity<ApiResponse<CenterDto>> createCenter(@Valid @RequestBody CenterRequestDto requestDto) {
        CenterDto createdCenter = centerService.create(requestDto);
        ApiResponse<CenterDto> response = ApiResponse.success(createdCenter, "Center created successfully.");
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<CenterDto>>> getAllCenters() {
        List<CenterDto> centers = centerService.findAll();
        ApiResponse<List<CenterDto>> response = ApiResponse.success(centers, "Centers retrieved successfully.");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CenterDto>> getCenterById(@PathVariable Integer id) {
        CenterDto center = centerService.findById(id);
        ApiResponse<CenterDto> response = ApiResponse.success(center, "Center retrieved successfully.");
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CenterDto>> updateCenter(@PathVariable Integer id, @Valid @RequestBody CenterRequestDto requestDto) {
        CenterDto updatedCenter = centerService.update(id, requestDto);
        ApiResponse<CenterDto> response = ApiResponse.success(updatedCenter, "Center updated successfully.");
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteCenter(@PathVariable Integer id) {
        centerService.delete(id);
        ApiResponse<Void> response = ApiResponse.success("Center deleted successfully.");
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{centerId}/freshers/{fresherId}")
    public ResponseEntity<ApiResponse<Void>> addFresherToCenter(@PathVariable Integer centerId, @PathVariable Integer fresherId) {
        centerService.addFresherToCenter(centerId, fresherId);
        ApiResponse<Void> response = ApiResponse.success("Fresher assigned to center successfully.");
        return ResponseEntity.ok(response);
    }
}
