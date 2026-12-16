package com.example.task_app.web.task;

import com.example.task_app.domain.task.TaskEntity;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
public class TaskForm {
    @NotBlank
    @Size(min = 1, max = 100, message = "1～100文字で入力して下さい")
    private String title;

    @NotBlank
    @Size(min = 1, max = 100, message = "1～100文字で入力して下さい")
    private String description;

    private String status;

    @FutureOrPresent(message = "期限は今日以降の日付を指定してください")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate dueDate;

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
