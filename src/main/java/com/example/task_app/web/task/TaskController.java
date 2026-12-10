package com.example.task_app.web.task;

import com.example.task_app.domain.task.TaskEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/tasks")
public class TaskController {
    @GetMapping
    public String showList(Model model) {
        var taskList = List.of(
                new TaskEntity(1, "概要1", "詳細1")
        );
        model.addAttribute("taskList", taskList);
        return "tasks/list";
    }
}
