package com.example.task_app.web.task;

import com.example.task_app.domain.task.TaskEntity;
import com.example.task_app.domain.task.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {
    private final TaskService taskService;

    @GetMapping
    public String showList(TaskSearchForm form, Model model) {

        model.addAttribute("taskList" ,taskService.search(form.getTitle(), form.getStatus()));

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
    public String showNew(@ModelAttribute TaskCreateForm form) {

        return "tasks/new";
    }

    @PostMapping
    public String create(@Validated TaskCreateForm form, BindingResult bindingResult, Model model) {
        if(bindingResult.hasErrors()) {
            return showNew(form);
        }

        taskService.create(form.getTitle(), form.getDescription(), form.getStatus(), form.getDueDate());
        return "redirect:/tasks";
    }

    @GetMapping("/{taskId}/edit")
    public String showEdit(@PathVariable("taskId") int taskId, Model model) {
        TaskEntity task = taskService.findById(taskId);
        model.addAttribute("task", task);

        TaskCreateForm form = new TaskCreateForm();
        form.setTitle(task.getTitle());
        form.setDescription(task.getDescription());
        form.setStatus(task.getStatus());
        form.setDueDate(task.getDueDate());
        model.addAttribute("taskForm", form);

        return "tasks/edit";
    }

    @PostMapping("/{taskId}/edit")
    public String edit(@PathVariable("taskId") int taskId, @Validated TaskCreateForm form, BindingResult bindingResult, Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("task", taskService.findById(taskId));
            return "tasks/edit";
        }
        taskService.edit(taskId, form.getTitle(), form.getDescription(), form.getStatus(), form.getDueDate());
        return "redirect:/tasks/" + taskId;
    }

    @PostMapping("/{taskId}/delete")
    public String delete(@PathVariable("taskId") int taskId) {
        taskService.delete(taskId);
        return "redirect:/tasks";
    }
}
