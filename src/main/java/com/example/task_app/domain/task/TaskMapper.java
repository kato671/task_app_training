package com.example.task_app.domain.task;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface TaskMapper {
    @Select("SELECT * FROM tasks")
    List<TaskEntity> findAll();

    @Select("SELECT * FROM tasks WHERE id = #{taskId}")
    TaskEntity findById(long taskId);
}
