package com.dangdh.fresher_management.mapper;

import com.dangdh.fresher_management.dto.request.FresherCreateDto;
import com.dangdh.fresher_management.dto.request.FresherUpdateDto;
import com.dangdh.fresher_management.dto.response.FresherDto;
import com.dangdh.fresher_management.entity.Fresher;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class FresherMapper {

    // Inject các mapper phụ trợ
    private final CenterMapper centerMapper;
    private final ProgrammingLanguageMapper languageMapper;

    /**
     * Chuyển từ Fresher Entity sang FresherDto (dùng để trả về cho client).
     */
    public FresherDto toDto(Fresher fresher) {
        if (fresher == null) {
            return null;
        }

        BigDecimal averageScore = calculateAverage(fresher);

        return FresherDto.builder()
                .id(fresher.getId())
                .fullName(fresher.getFullName())
                .email(fresher.getEmail())
                .phoneNumber(fresher.getPhoneNumber())
                .dateOfBirth(fresher.getDateOfBirth())
                .address(fresher.getAddress())
                .assignment1Score(fresher.getAssignment1Score())
                .assignment2Score(fresher.getAssignment2Score())
                .assignment3Score(fresher.getAssignment3Score())
                .averageScore(averageScore)
                .center(centerMapper.toDto(fresher.getCenter()))
                .languages(fresher.getLanguages().stream()
                        .map(languageMapper::toDto)
                        .collect(Collectors.toSet()))
                .build();
    }

    /**
     * Chuyển từ FresherCreateDto sang Fresher Entity (dùng khi tạo mới).
     */
    public Fresher toEntity(FresherCreateDto createDto) {
        if (createDto == null) {
            return null;
        }

        Fresher fresher = new Fresher();
        fresher.setFullName(createDto.getFullName());
        fresher.setEmail(createDto.getEmail());
        fresher.setPhoneNumber(createDto.getPhoneNumber());
        fresher.setDateOfBirth(createDto.getDateOfBirth());
        fresher.setAddress(createDto.getAddress());

        return fresher;
    }

    /**
     * Cập nhật một Fresher Entity từ FresherUpdateDto (dùng khi update).
     */
    public void updateEntity(Fresher fresher, FresherUpdateDto updateDto) {
        if (updateDto == null || fresher == null) {
            return;
        }

        fresher.setFullName(updateDto.getFullName());
        fresher.setPhoneNumber(updateDto.getPhoneNumber());
        fresher.setDateOfBirth(updateDto.getDateOfBirth());
        fresher.setAddress(updateDto.getAddress());
        fresher.setAssignment1Score(updateDto.getAssignment1Score());
        fresher.setAssignment2Score(updateDto.getAssignment2Score());
        fresher.setAssignment3Score(updateDto.getAssignment3Score());
    }

    private BigDecimal calculateAverage(Fresher fresher) {
        if (fresher.getAssignment1Score() == null || fresher.getAssignment2Score() == null || fresher.getAssignment3Score() == null) {
            return null;
        }
        return fresher.getAssignment1Score()
                .add(fresher.getAssignment2Score())
                .add(fresher.getAssignment3Score())
                .divide(new BigDecimal("3"), 2, RoundingMode.HALF_UP);
    }
}
