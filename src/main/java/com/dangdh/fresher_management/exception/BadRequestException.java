package com.dangdh.fresher_management.exception;

public class BadRequestException extends AppException {
    public BadRequestException(ErrorCode errorCode, Object... args) {
        super(errorCode, args);
    }
}