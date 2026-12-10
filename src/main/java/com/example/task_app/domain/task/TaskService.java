package com.example.task_app.domain.task;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {
    private final TaskMapper taskMapper;
    public List<TaskEntity> findAll() {
        return taskMapper.findAll();
    }

    public TaskEntity findById(long taskId) {
        return taskMapper.findById(taskId);
    }
}
