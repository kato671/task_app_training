package com.example.task_app.domain.task;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface TaskMapper {
    @Select("SELECT * FROM tasks")
    List<TaskEntity> findAll();

    @Select("SELECT * FROM tasks WHERE id = #{taskId}")
    TaskEntity findById(int taskId);

    @Insert("INSERT INTO tasks (title, description, status, due_date)"
            + "VALUES (#{title}, #{description}, #{status}, #{dueDate})")
    void insert(String title, String description, String status, LocalDate dueDate);

    @Update("UPDATE tasks SET title=#{title}, description=#{description},"
            + "status=#{status}, due_date=#{dueDate} WHERE id=#{id}")
    void update(int id, String title, String description, String status, LocalDate dueDate);
}
