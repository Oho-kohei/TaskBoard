package com.example.taskboard.entity;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class Category {

    private Long id;

    private String name;

    private LocalDateTime createdAt;

    private int taskCount;
}