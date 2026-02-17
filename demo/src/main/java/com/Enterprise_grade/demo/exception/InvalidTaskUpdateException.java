package com.Enterprise_grade.demo.exception;

public class InvalidTaskUpdateException extends RuntimeException{
    public InvalidTaskUpdateException(String message) {
        super(message);
    }
}
