package com.example.taskboard.entity;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum TaskStatus {

    TODO("未着手"),
    IN_PROGRESS("進行中"),
    DONE("完了");

    private final String label;
}