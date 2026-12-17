package com.example.service;

import com.example.exception.TaskNotFoundException;
import com.example.model.Task;
import com.example.model.TaskDTO;
import com.example.repository.TaskRepository;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service(value = "taskServiceImpl2")
public class TaskServiceImplV2 implements TaskService{

    private final TaskRepository taskRepository;
    private final ModelMapper modelMapper;

    @Autowired
    public TaskServiceImplV2(TaskRepository taskRepository,ModelMapper modelMapper) {
        this.taskRepository = taskRepository;
        this.modelMapper=modelMapper;
    }

    @Override
    public List<TaskDTO> getAllTasks() {
        return taskRepository.findAll().stream().map(n->modelMapper.map(n, TaskDTO.class)).collect(Collectors.toList());
    }

    @Override
    @Transactional
    public TaskDTO createTask(TaskDTO taskDTO) {
        return modelMapper.map(taskRepository.save(modelMapper.map(taskDTO, Task.class)), TaskDTO.class);
    }

    @Override
    public Optional<TaskDTO> getTaskById(Integer id) {
        return Optional.ofNullable(modelMapper.map(taskRepository.findById(id).orElseThrow(()->new TaskNotFoundException("Task with id "+id+" doesn't exists")), TaskDTO.class));
    }

    @Override
    @Transactional
    public Optional<TaskDTO> updateTask(Integer id, TaskDTO updateTask) {
        Task task = taskRepository.findById(id).orElseThrow(() -> new TaskNotFoundException("Task with id " + id + " doesn't exists"));
        task.setName(updateTask.getName());
        task.setCompleted(updateTask.isCompleted());
        return Optional.ofNullable(modelMapper.map(task,TaskDTO.class));
    }

    @Override
    @Transactional
    public boolean deleteTask(Integer id) {
        taskRepository.delete(taskRepository.findById(id).
                orElseThrow(()->new TaskNotFoundException("Task with id "+id+" doesn't exists")));
        return  true;
    }
}
