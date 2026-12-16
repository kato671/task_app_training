package com.example.task_app.domain.task;

import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface TaskMapper {

    List<TaskEntity> findAll();

    List<TaskEntity> search(@Param("title") String title, @Param("status") String status, @Param("sort") String sort);

    TaskEntity findById(int taskId);

    void create(TaskEntity task);

    void edit(@Param("id") int id, @Param("task") TaskEntity task);

    void delete(int id);
}
