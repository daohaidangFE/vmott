package com.dangdh.fresher_management.dto.response;


import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

/**
 * Lớp vỏ chung cho TẤT CẢ các response từ API.
 * Sử dụng Generic <T> để có thể chứa bất kỳ loại dữ liệu nào.
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {

    private boolean success;

    private String message;

    private T data;

    private ErrorDetails error;

    public static <T> ApiResponse<T> success(T data, String message) {
        return ApiResponse.<T>builder()
                .success(true)
                .message(message)
                .data(data)
                .build();
    }

    public static ApiResponse<Void> success(String message) {
        return ApiResponse.<Void>builder()
                .success(true)
                .message(message)
                .build();
    }

    public static ApiResponse<Void> error(String code, String message) {
        return ApiResponse.<Void>builder()
                .success(false)
                .message(message)
                .error(ErrorDetails.builder().code(code).build()) // <-- Tạo object ErrorDetails ở đây
                .build();
    }

    @Getter
    @Setter
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ErrorDetails {
        private String code;

    }
}