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

    public List<TaskEntity> search(String title, String status, String sort) {
        return taskMapper.search(title, status, sort);
    }

    public TaskEntity findById(int taskId) {
        return taskMapper.findById(taskId);
    }

    public void create(TaskEntity task) {
        taskMapper.create(task);
    }

    public void edit(int id, TaskEntity task) {
        taskMapper.edit(id, task);
    }

    public void delete(int id) {
        taskMapper.delete(id);
    }
}
