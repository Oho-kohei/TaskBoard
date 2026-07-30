package com.example.taskboard.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.taskboard.entity.Task;
import com.example.taskboard.form.TaskForm;
import com.example.taskboard.service.CategoryService;
import com.example.taskboard.service.TaskService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
@Controller
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;
    private final CategoryService categoryService;

    @GetMapping("/tasks")
    public String list(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(defaultValue = "1") int page,
            Model model) {

        int size = 5;

        int totalCount = taskService.count(
                keyword,
                status,
                categoryId
        );

        int totalPages = (int) Math.ceil(
                (double) totalCount / size
        );

        if (page < 1) {
            page = 1;
        }

        if (totalPages > 0 && page > totalPages) {
            page = totalPages;
        }

        model.addAttribute(
                "tasks",
                taskService.search(
                        keyword,
                        status,
                        categoryId,
                        page,
                        size
                )
        );

        model.addAttribute("keyword", keyword);
        model.addAttribute("status", status);
        model.addAttribute("categoryId", categoryId);
        model.addAttribute("categories", categoryService.findAll());

        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);

        return "tasks/list";
    }

    @GetMapping("/tasks/new")
    public String newTask(Model model) {
        model.addAttribute("taskForm", new TaskForm());
        model.addAttribute("categories", categoryService.findAll());
        return "tasks/form";
    }

    @PostMapping("/tasks")
    public String create(
            @Valid @ModelAttribute("taskForm") TaskForm taskForm,
            BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute(
                    "categories",
                    categoryService.findAll()
            );

            return "tasks/form";
        }

        taskService.create(taskForm);

        return "redirect:/tasks";
    }
    
    @GetMapping("/tasks/{id}")
    public String detail(@PathVariable Long id, Model model) {

        model.addAttribute("task", taskService.findById(id));

        return "tasks/detail";
    }
    @GetMapping("/tasks/{id}/edit")
    public String edit(@PathVariable Long id, Model model) {

        Task task = taskService.findById(id);

        TaskForm taskForm = new TaskForm();
        taskForm.setTitle(task.getTitle());
        taskForm.setDescription(task.getDescription());
        taskForm.setCategoryId(task.getCategoryId());
        taskForm.setPriority(task.getPriority());
        taskForm.setDueDate(task.getDueDate());

        model.addAttribute("taskId", id);
        model.addAttribute("taskForm", taskForm);
        model.addAttribute("categories", categoryService.findAll());

        return "tasks/edit";
    }
    
    @PostMapping("/tasks/{id}")
    public String update(
            @PathVariable Long id,
            @Valid @ModelAttribute("taskForm") TaskForm taskForm,
            BindingResult bindingResult,
            Model model,
            RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {

            model.addAttribute("taskId", id);
            model.addAttribute(
                    "categories",
                    categoryService.findAll()
            );

            return "tasks/edit";
        }

        taskService.update(id, taskForm);

        redirectAttributes.addFlashAttribute(
                "message",
                "タスクを更新しました。"
        );

        return "redirect:/tasks";
    }
    
    @PostMapping("/tasks/{id}/delete")
    public String delete(@PathVariable Long id) {
    	
    	taskService.delete(id);
    	
    	return"redirect:/tasks";
    }
    
    @PostMapping("/tasks/{id}/complete")
    public String complete(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        taskService.complete(id);

        redirectAttributes.addFlashAttribute(
                "message",
                "タスクを完了しました。"
        );

        return "redirect:/tasks";
    }
}