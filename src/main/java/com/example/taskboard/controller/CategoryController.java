package com.example.taskboard.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.taskboard.entity.Category;
import com.example.taskboard.form.CategoryForm;
import com.example.taskboard.service.CategoryService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping("/categories")
    public String list(Model model) {

        model.addAttribute(
                "categories",
                categoryService.findAll()
        );

        model.addAttribute(
                "categoryForm",
                new CategoryForm()
        );

        return "categories/list";
    }

    @PostMapping("/categories")
    public String create(
            @Valid CategoryForm categoryForm,
            BindingResult bindingResult,
            Model model,
            RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {

            model.addAttribute(
                    "categories",
                    categoryService.findAll()
            );

            return "categories/list";
        }

        Category category = new Category();
        category.setName(categoryForm.getName().trim());

        boolean created = categoryService.create(category);

        if (!created) {

            model.addAttribute(
                    "categories",
                    categoryService.findAll()
            );

            model.addAttribute(
                    "message",
                    "同じ名前のカテゴリは登録できません。"
            );

            return "categories/list";
        }

        redirectAttributes.addFlashAttribute(
                "message",
                "カテゴリを登録しました。"
        );

        return "redirect:/categories";
    }

    @PostMapping("/categories/{id}/delete")
    public String delete(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        boolean deleted = categoryService.delete(id);

        if (!deleted) {
            redirectAttributes.addFlashAttribute(
                    "message",
                    "使用中のカテゴリは削除できません。"
            );

            return "redirect:/categories";
        }

        redirectAttributes.addFlashAttribute(
                "message",
                "カテゴリを削除しました。"
        );

        return "redirect:/categories";
    }
}