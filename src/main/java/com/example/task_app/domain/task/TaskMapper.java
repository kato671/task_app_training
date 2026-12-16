package com.example.task_app.domain.task;

import org.apache.ibatis.annotations.*;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface TaskMapper {

    List<TaskEntity> findAll();

    List<TaskEntity> search(@Param("title") String title, @Param("status") String status);

    TaskEntity findById(int taskId);

    void create(String title, String description, String status, LocalDate dueDate);

    void edit(int id, String title, String description, String status, LocalDate dueDate);

    void delete(int id);
}
