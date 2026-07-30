package com.example.taskboard.exception;

public class TaskNotFoundException extends RuntimeException {

    public TaskNotFoundException(Long id) {
        super("タスクが存在しません。ID=" + id);
    }

}