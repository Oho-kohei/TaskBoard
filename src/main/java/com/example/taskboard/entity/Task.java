package com.example.taskboard.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class Task {

    private Long id;

    private String title;

    private String description;

    private Long categoryId;

    private Category category;

    private Priority priority;

    private TaskStatus status;

    private LocalDate dueDate;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    public boolean isOverdue() {
        return dueDate != null
                && dueDate.isBefore(LocalDate.now())
                && status != TaskStatus.DONE;
    }
}