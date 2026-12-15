package com.example.task_app.domain.task;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {
    private final TaskMapper taskMapper;
    public List<TaskEntity> findAll() {
        return taskMapper.findAll();
    }

    public List<TaskEntity> search(String title, String status) {
        return taskMapper.search(title, status);
    }

    public TaskEntity findById(int taskId) {
        return taskMapper.findById(taskId);
    }

    public void create(String title, String description, String status, LocalDate dueDate) {
        taskMapper.create(title, description, status, dueDate);
    }

    public void edit(int id, String title, String description, String status, LocalDate dueDate) {
        taskMapper.edit(id, title, description, status, dueDate);
    }

    public void delete(int id) {
        taskMapper.delete(id);
    }
}
