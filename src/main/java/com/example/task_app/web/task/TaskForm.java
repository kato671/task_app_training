package com.example.task_app.web.task;

import lombok.Data;

import java.time.LocalDate;

@Data
public class TaskForm {
    private String title;
    private String description;
    private String status;
    private LocalDate dueDate;
}
