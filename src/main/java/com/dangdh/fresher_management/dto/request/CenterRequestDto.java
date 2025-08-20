package com.dangdh.fresher_management.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class CenterRequestDto {

    @NotBlank(message = "Center name cannot be blank.")
    @Size(max = 255, message = "Center name must not exceed 255 characters.")
    private String name;

    @Size(max = 500, message = "Address must not exceed 500 characters.")
    private String address;

}