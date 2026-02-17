package com.Enterprise_grade.demo.exception;

public class TaskAlreadyCompletedException extends  RuntimeException{
    public TaskAlreadyCompletedException(String message) {
        super(message);
    }
}
