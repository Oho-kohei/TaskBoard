package com.example.taskboard.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.taskboard.entity.Category;
import com.example.taskboard.mapper.CategoryMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryMapper categoryMapper;

    public List<Category> findAll() {
        return categoryMapper.findAll();
    }

    public boolean create(Category category) {

        int count = categoryMapper.countByName(category.getName());

        if (count > 0) {
            return false;
        }

        categoryMapper.insert(category);

        return true;
    }

    public boolean delete(Long id) {

        int taskCount = categoryMapper.countTasks(id);

        if (taskCount > 0) {
            return false;
        }

        categoryMapper.delete(id);

        return true;
    }
}