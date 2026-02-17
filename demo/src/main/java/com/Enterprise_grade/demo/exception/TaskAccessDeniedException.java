package com.Enterprise_grade.demo.exception;

public class TaskAccessDeniedException extends  RuntimeException{
    public TaskAccessDeniedException(String message) {
        super(message);
    }
}
