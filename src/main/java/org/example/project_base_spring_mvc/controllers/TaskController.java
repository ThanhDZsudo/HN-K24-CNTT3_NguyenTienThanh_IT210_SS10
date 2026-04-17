package org.example.project_base_spring_mvc.controllers;

import jakarta.validation.Valid;
import org.example.project_base_spring_mvc.models.TaskItem;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    private final List<TaskItem> taskItems = new ArrayList<>();

    public TaskController() {
        taskItems.add(new TaskItem("T001", "Hoàn thành bài tập Java", LocalDate.now().plusDays(2), "HIGH"));
        taskItems.add(new TaskItem("T002", "Đọc tài liệu bài mới", LocalDate.now().plusDays(5), "MEDIUM"));
    }

    @GetMapping
    public String listTasks(Model model) {
        model.addAttribute("tasks", taskItems);
        return "task-list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("taskItem", new TaskItem());
        return "task-form";
    }

    @PostMapping
    public String createTask(@Valid @ModelAttribute("taskItem") TaskItem taskItem,
                             BindingResult bindingResult,
                             Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("taskItem", taskItem);
            return "task-form";
        }

        taskItems.add(taskItem);
        return "redirect:/tasks";
    }
}

