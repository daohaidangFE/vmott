package com.dangdh.fresher_management.controller;

import com.dangdh.fresher_management.dto.request.FresherCreateDto;
import com.dangdh.fresher_management.dto.request.FresherUpdateDto;
import com.dangdh.fresher_management.dto.response.ApiResponse;
import com.dangdh.fresher_management.dto.response.FresherDto;
import com.dangdh.fresher_management.service.FresherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/freshers")
@RequiredArgsConstructor
public class FresherController {

    private final FresherService fresherService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<FresherDto>> createFresher(@Valid @RequestBody FresherCreateDto createDto) {
        FresherDto createdFresher = fresherService.create(createDto);
        ApiResponse<FresherDto> response = ApiResponse.success(createdFresher, "Fresher created successfully.");
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<FresherDto>>> getAllFreshers(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String email,
            @RequestParam(required = false) String programmingLanguage) {
        List<FresherDto> freshers = fresherService.search(name, email, programmingLanguage);
        ApiResponse<List<FresherDto>> response = ApiResponse.success(freshers, "Freshers retrieved successfully.");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<FresherDto>> getFresherById(@PathVariable Integer id) {
        FresherDto fresher = fresherService.findById(id);
        ApiResponse<FresherDto> response = ApiResponse.success(fresher, "Fresher retrieved successfully.");
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<FresherDto>> updateFresher(@PathVariable Integer id, @Valid @RequestBody FresherUpdateDto updateDto) {
        FresherDto updatedFresher = fresherService.update(id, updateDto);
        ApiResponse<FresherDto> response = ApiResponse.success(updatedFresher, "Fresher updated successfully.");
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteFresher(@PathVariable Integer id) {
        fresherService.delete(id);
        ApiResponse<Void> response = ApiResponse.success("Fresher deleted successfully.");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/count")
    public ResponseEntity<ApiResponse<Long>> countFreshers() {
        long count = fresherService.count();
        ApiResponse<Long> response = ApiResponse.success(count, "Total fresher count retrieved.");
        return ResponseEntity.ok(response);
    }
}
