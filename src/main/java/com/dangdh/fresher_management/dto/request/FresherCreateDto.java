package com.dangdh.fresher_management.dto.request;

import jakarta.validation.constraints.*;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;
import java.util.Set;

@Getter
@Setter
@Builder
public class FresherCreateDto {

    @NotBlank(message = "Full name is required.")
    @Size(max = 255, message = "Full name must be less than 255 characters.")
    private String fullName;

    @NotBlank(message = "Email is required.")
    @Email(message = "Email format is invalid.")
    @Size(max = 255, message = "Email must be less than 255 characters.")
    private String email;

    @Pattern(regexp = "^(0[3|5|7|8|9])+([0-9]{8})$", message = "Invalid Vietnamese phone number format.")
    private String phoneNumber;

    @Past(message = "Date of birth must be in the past.")
    private LocalDate dateOfBirth;

    @Size(max = 500, message = "Address must not exceed 500 characters.")
    private String address;

    @NotNull(message = "Center ID is required.")
    private Integer centerId;

    private Set<Integer> languageIds;
}
