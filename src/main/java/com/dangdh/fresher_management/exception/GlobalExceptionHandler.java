// src/main/java/com/dangdh/fresher_management/exception/GlobalExceptionHandler.java
package com.dangdh.fresher_management.exception;

import com.dangdh.fresher_management.dto.response.ApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.text.MessageFormat;
import java.util.stream.Collectors;

@ControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(AppException.class)
    public ResponseEntity<ApiResponse<Void>> handleAppException(AppException ex) {
        ErrorCode errorCode = ex.getErrorCode();
        String formattedMessage = MessageFormat.format(errorCode.getMessage(), ex.getArgs());
        ApiResponse<Void> apiResponse = ApiResponse.error(errorCode.getCode(), formattedMessage);
        log.warn("AppException occurred: code={}, message='{}'", errorCode.getCode(), formattedMessage);
        return new ResponseEntity<>(apiResponse, errorCode.getStatus());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Void>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        String errorMessage = ex.getBindingResult().getFieldErrors().stream()
                .map(error -> String.format("Field '%s': %s", error.getField(), error.getDefaultMessage()))
                .collect(Collectors.joining("; "));
        String errorCode = "VALIDATION_ERROR";
        ApiResponse<Void> apiResponse = ApiResponse.error(errorCode, errorMessage);
        log.warn("Validation failed: {}", errorMessage);
        return new ResponseEntity<>(apiResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleUncategorizedException(Exception ex) {
        ErrorCode errorCode = ErrorCode.UNCATEGORIZED_EXCEPTION;
        ApiResponse<Void> apiResponse = ApiResponse.error(errorCode.getCode(), errorCode.getMessage());
        log.error("An uncategorized exception occurred", ex);
        return new ResponseEntity<>(apiResponse, errorCode.getStatus());
    }
}
