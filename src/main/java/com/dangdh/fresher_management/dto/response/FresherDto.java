package com.dangdh.fresher_management.dto.response;

import com.dangdh.fresher_management.dto.ProgrammingLanguageDto;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;

@Getter
@Setter
@Builder
public class FresherDto {
    private Integer id;
    private String fullName;
    private String email;
    private String phoneNumber;
    private LocalDate dateOfBirth;
    private String address;
    private BigDecimal assignment1Score;
    private BigDecimal assignment2Score;
    private BigDecimal assignment3Score;
    private BigDecimal averageScore;
    private CenterDto center;
    private Set<ProgrammingLanguageDto> languages;
}
