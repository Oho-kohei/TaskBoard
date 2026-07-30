package com.example.taskboard.entity;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Priority {

    HIGH("高"),
    MEDIUM("中"),
    LOW("低");

    private final String label;
}