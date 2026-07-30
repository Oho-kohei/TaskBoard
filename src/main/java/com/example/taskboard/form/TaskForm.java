package com.example.taskboard.form;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import com.example.taskboard.entity.Priority;
import com.example.taskboard.entity.TaskStatus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class TaskForm {

    private Long id;

    @NotBlank(message = "タイトルを入力してください")
    @Size(max = 50, message = "タイトルは50文字以内で入力してください")
    private String title;

    @Size(max = 500, message = "詳細は500文字以内で入力してください")
    private String description;

    @NotNull(message = "カテゴリを選択してください")
    private Long categoryId;

    @NotNull(message = "優先度を選択してください")
    private Priority priority = Priority.MEDIUM;

    private TaskStatus status = TaskStatus.TODO;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate dueDate;
}