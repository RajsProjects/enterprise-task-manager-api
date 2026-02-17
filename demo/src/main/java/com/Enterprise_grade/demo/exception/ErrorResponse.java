package com.Enterprise_grade.demo.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ErrorResponse {
    private String errorCode;      // e.g. TASK_NOT_FOUND
    private String message;        // Human-readable message
    private int status;            // HTTP status code
    private String path;           // API path
    private LocalDateTime timestamp;
}
