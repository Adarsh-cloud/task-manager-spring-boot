package com.example.service;

import com.example.model.TaskDTO;

import java.util.List;
import java.util.Optional;

public interface TaskService {
    public List<TaskDTO> getAllTasks();

    public TaskDTO createTask(TaskDTO task);

    public Optional<TaskDTO> getTaskById(Integer id);

    public Optional<TaskDTO> updateTask(Integer id, TaskDTO updateTask);

    public boolean deleteTask(Integer id);

}
