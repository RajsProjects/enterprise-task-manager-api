package com.Enterprise_grade.demo.exception;

public class InvalidTaskStatusTransitionException extends RuntimeException{
    public InvalidTaskStatusTransitionException(String message) {
        super(message);
    }
}
