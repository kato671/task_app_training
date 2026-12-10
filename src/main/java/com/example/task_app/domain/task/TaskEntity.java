package com.example.task_app.domain.task;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class TaskEntity {
    private int id;
    private String summary;
    private String description;
}
