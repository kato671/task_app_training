package com.example.task_app.web.task;

import com.example.task_app.domain.task.TaskEntity;
import com.example.task_app.domain.task.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.config.Task;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Controller
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {
    private final TaskService taskService;

    @GetMapping
    public String showList(Model model) {
        model.addAttribute("taskList", taskService.findAll());
        return "tasks/list";
    }

    @GetMapping("/{taskId}")
    public String showDetail(@PathVariable("taskId") long taskId, Model model) {
        var dummyEntity = new TaskEntity (
                1,"a","a","TODO",
                LocalDate.of(2026,12,31),
                LocalDateTime.of(2026,12,10,0,0)
        );
        model.addAttribute("task", dummyEntity);
        return "tasks/detail";
    }
}
