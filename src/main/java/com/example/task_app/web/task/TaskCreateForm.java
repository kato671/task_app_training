package com.example.task_app.web.task;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
public class TaskCreateForm {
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
}
