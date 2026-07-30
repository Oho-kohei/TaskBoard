package com.example.taskboard.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.taskboard.entity.Category;

@Mapper
public interface CategoryMapper {

    List<Category> findAll();

    void insert(Category category);

    int countByName(@Param("name") String name);

    int countTasks(@Param("categoryId") Long categoryId);

    void delete(@Param("id") Long id);
}