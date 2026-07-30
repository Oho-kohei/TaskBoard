package com.example.taskboard.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.taskboard.entity.Task;

@Mapper
public interface TaskMapper {

    List<Task> findAll();

    List<Task> search(
            @Param("keyword") String keyword,
            @Param("status") String status,
            @Param("categoryId") Long categoryId,
            @Param("limit") int limit,
            @Param("offset") int offset);
    
    int count(
            @Param("keyword") String keyword,
            @Param("status") String status,
            @Param("categoryId") Long categoryId);

    void insert(Task task);

    Task findById(Long id);

    void update(Task task);

    void delete(Long id);

    void complete(Long id);
}