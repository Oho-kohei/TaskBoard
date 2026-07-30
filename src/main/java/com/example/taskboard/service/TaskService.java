package com.example.taskboard.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.taskboard.entity.Task;
import com.example.taskboard.entity.TaskStatus;
import com.example.taskboard.exception.TaskNotFoundException;
import com.example.taskboard.form.TaskForm;
import com.example.taskboard.mapper.TaskMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskMapper taskMapper;

    public List<Task> findAll() {
        return taskMapper.findAll();
    }

    public List<Task> search(
            String keyword,
            String status,
            Long categoryId,
            int page,
            int size) {

        int offset = (page - 1) * size;

        return taskMapper.search(
                keyword,
                status,
                categoryId,
                size,
                offset
        );
    }

    public int count(
            String keyword,
            String status,
            Long categoryId) {

        return taskMapper.count(
                keyword,
                status,
                categoryId
        );
    }

    public Task findById(Long id) {

        Task task = taskMapper.findById(id);

        if (task == null) {
            throw new TaskNotFoundException(id);
        }

        return task;
    }

    public void create(TaskForm taskForm) {

        Task task = new Task();

        task.setTitle(taskForm.getTitle());
        task.setDescription(taskForm.getDescription());
        task.setCategoryId(taskForm.getCategoryId());
        task.setPriority(taskForm.getPriority());
        task.setStatus(TaskStatus.TODO);
        task.setDueDate(taskForm.getDueDate());

        taskMapper.insert(task);
    }

    public void update(Long id, TaskForm taskForm) {

        Task currentTask = findById(id);

        Task task = new Task();

        task.setId(id);
        task.setTitle(taskForm.getTitle());
        task.setDescription(taskForm.getDescription());
        task.setCategoryId(taskForm.getCategoryId());
        task.setPriority(taskForm.getPriority());
        task.setStatus(currentTask.getStatus());
        task.setDueDate(taskForm.getDueDate());

        taskMapper.update(task);
    }

    public void delete(Long id) {

        findById(id);

        taskMapper.delete(id);
    }

    public void complete(Long id) {

        findById(id);

        taskMapper.complete(id);
    }
}