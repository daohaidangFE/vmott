package com.dangdh.fresher_management.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {

    // Lỗi chung
    UNCATEGORIZED_EXCEPTION(HttpStatus.INTERNAL_SERVER_ERROR, "E-0001", "An unexpected internal server error occurred."),

    // Lỗi liên quan đến Resource
    RESOURCE_NOT_FOUND(HttpStatus.NOT_FOUND, "E-1001", "Resource {0} not found with identifier: {1}"),

    // Lỗi nghiệp vụ & validation
    EMAIL_ALREADY_EXISTS(HttpStatus.BAD_REQUEST, "E-2001", "Email ''{0}'' already exists."),
    NAME_ALREADY_EXISTS(HttpStatus.BAD_REQUEST, "E-2002", "Name ''{0}'' already exists."),
    PROJECT_CODE_ALREADY_EXISTS(HttpStatus.BAD_REQUEST, "E-2003", "Project code ''{0}'' already exists."),
    FRESHER_ALREADY_IN_PROJECT(HttpStatus.BAD_REQUEST, "E-2004", "Fresher is already in this project."),
    FRESHER_NOT_IN_PROJECT(HttpStatus.NOT_FOUND, "E-2005", "Fresher is not in this project."),
    CENTER_HAS_PROJECTS(HttpStatus.BAD_REQUEST, "E-2006", "Cannot delete center with id {0} because it still has associated projects.");

    private final HttpStatus status;
    private final String code;
    private final String message;
}
