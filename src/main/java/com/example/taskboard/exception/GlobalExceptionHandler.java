package com.example.taskboard.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(TaskNotFoundException.class)
    public String handleTaskNotFoundException(
            TaskNotFoundException exception,
            Model model) {

        model.addAttribute(
                "message",
                exception.getMessage()
        );

        return "error/task-not-found";
    }
}