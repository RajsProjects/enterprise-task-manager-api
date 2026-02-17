package com.Enterprise_grade.demo.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private ErrorResponse buildError(
            String code,
            String message,             //parameters
            HttpStatus status,
            HttpServletRequest request
    ) {
        return new ErrorResponse(
                code,
                message,
                status.value(),
                request.getRequestURI(),
                LocalDateTime.now()
        );
    }

//Task Not Found → 404 NOT FOUND
    @ExceptionHandler(TaskNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleTaskNotFound(
            TaskNotFoundException ex,
            HttpServletRequest request
    ) {
        return new ResponseEntity<>(
                buildError(
                        "TASK_NOT_FOUND",
                        ex.getMessage(),
                        HttpStatus.NOT_FOUND,
                        request
                ),
                HttpStatus.NOT_FOUND
        );
    }

//Invalid Status Transition → 400 BAD REQUEST
    @ExceptionHandler(InvalidTaskStatusTransitionException.class)
    public ResponseEntity<ErrorResponse> handleInvalidStatus(
            InvalidTaskStatusTransitionException ex,
            HttpServletRequest request
    ) {
        return new ResponseEntity<>(
                buildError(
                        "INVALID_STATUS_TRANSITION",
                        ex.getMessage(),
                        HttpStatus.BAD_REQUEST,
                        request
                ),
                HttpStatus.BAD_REQUEST
        );
    }

//Task Already Completed → 409 CONFLICT
@ExceptionHandler(TaskAlreadyCompletedException.class)
public ResponseEntity<ErrorResponse> handleTaskCompleted(
        TaskAlreadyCompletedException ex,
        HttpServletRequest request
) {
    return new ResponseEntity<>(
            buildError(
                    "TASK_ALREADY_COMPLETED",
                    ex.getMessage(),
                    HttpStatus.CONFLICT,
                    request
            ),
            HttpStatus.CONFLICT
    );
}

//Invalid Task Update → 400 BAD REQUEST
@ExceptionHandler(InvalidTaskUpdateException.class)
public ResponseEntity<ErrorResponse> handleInvalidUpdate(
        InvalidTaskUpdateException ex,
        HttpServletRequest request
) {
    return new ResponseEntity<>(
            buildError(
                    "INVALID_TASK_UPDATE",
                    ex.getMessage(),
                    HttpStatus.BAD_REQUEST,
                    request
            ),
            HttpStatus.BAD_REQUEST
    );
}

//Access Denied → 403 FORBIDDEN
@ExceptionHandler(TaskAccessDeniedException.class)
public ResponseEntity<ErrorResponse> handleAccessDenied(
        TaskAccessDeniedException ex,
        HttpServletRequest request
) {
    return new ResponseEntity<>(
            buildError(
                    "TASK_ACCESS_DENIED",
                    ex.getMessage(),
                    HttpStatus.FORBIDDEN,
                    request
            ),
            HttpStatus.FORBIDDEN
    );
}




}
