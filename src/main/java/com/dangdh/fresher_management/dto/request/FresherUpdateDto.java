package com.dangdh.fresher_management.dto.request;

import jakarta.validation.constraints.*;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;

@Getter
@Setter
@Builder
public class FresherUpdateDto {

    @NotBlank(message = "Full name is required.")
    @Size(max = 255)
    private String fullName;

    @Pattern(regexp = "^(0[3|5|7|8|9])+([0-9]{8})$", message = "Invalid Vietnamese phone number format.")
    private String phoneNumber;

    @Past(message = "Date of birth must be in the past.")
    private LocalDate dateOfBirth;

    @Size(max = 500)
    private String address;

    @Min(value = 0, message = "Score must be at least 0.")
    @Max(value = 10, message = "Score must be at most 10.")
    private BigDecimal assignment1Score;

    @Min(value = 0, message = "Score must be at least 0.")
    @Max(value = 10, message = "Score must be at most 10.")
    private BigDecimal assignment2Score;

    @Min(value = 0, message = "Score must be at least 0.")
    @Max(value = 10, message = "Score must be at most 10.")
    private BigDecimal assignment3Score;

    @NotNull(message = "Center ID is required.")
    private Integer centerId;

    private Set<Integer> languageIds;
}