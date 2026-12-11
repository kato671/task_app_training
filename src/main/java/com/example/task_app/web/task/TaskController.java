package com.example.task_app.web.task;

import com.example.task_app.domain.task.TaskEntity;
import com.example.task_app.domain.task.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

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
    public String showDetail(@PathVariable("taskId") int taskId, Model model, RedirectAttributes ra) {

        TaskEntity task = taskService.findById(taskId);

        if (task == null) {
            ra.addFlashAttribute("errorMessage", "指定されたIDは存在しません。");
            return "redirect:/tasks";
        }

        model.addAttribute("task", task);
        return "tasks/detail";

    }

    @GetMapping("/new")
    public String showNew() {

        return "tasks/new";
    }

    @PostMapping
    public String create(TaskForm form, Model model) {
        return showList(model);
    }
}
