package com.example.task_app.web.task;

import com.example.task_app.domain.task.TaskEntity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class TaskForm {
    @NotBlank
    @Size(min = 1, max = 100, message = "1～100文字で入力して下さい")
    private String title;

    @NotBlank
    @Size(min = 1, max = 100, message = "1～100文字で入力して下さい")
    private String description;

    private String status;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate dueDate;

    private LocalDateTime createdAt;

    public static TaskForm fromEntity(TaskEntity task) {
        TaskForm form = new TaskForm();
        form.setTitle(task.getTitle());
        form.setDescription(task.getDescription());
        form.setStatus(task.getStatus());
        form.setDueDate(task.getDueDate());
        return form;
    }

    public TaskEntity toEntity() {
        TaskEntity task = new TaskEntity();
        task.setTitle(this.title);
        task.setDescription(this.description);
        task.setStatus(this.status);
        task.setDueDate(this.dueDate);
        return task;
    }
}
