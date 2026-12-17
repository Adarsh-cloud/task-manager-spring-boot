package com.example.service;

import com.example.model.TaskDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class TaskServiceImpl implements TaskService {
    List<TaskDTO> taskDTO = new ArrayList<>();
    Logger logger = LoggerFactory.getLogger(TaskServiceImpl.class);

    @Override
    public List<TaskDTO> getAllTasks() {
        logger.info("Getting all tasks");
        return taskDTO;
    }

    @Override
    public TaskDTO createTask(TaskDTO task) {
        logger.info("Inside the create task");
        taskDTO.add(task);
        return task;
    }

    @Override
    public Optional<TaskDTO> getTaskById(Integer id) {
        logger.info("Inside the get task by id");
        return taskDTO.stream().filter(n -> Objects.equals(n.getId(), id)).findFirst();
    }

    @Override
    public Optional<TaskDTO> updateTask(Integer id, TaskDTO updateTask) {
        logger.info("Inside the update task");
        Optional<TaskDTO> updatedTaskDTOOpt = taskDTO.stream().filter(n -> Objects.equals(n.getId(), id)).
                map(
                        n -> {
                            n.setName(updateTask.getName());
                            n.setCompleted(updateTask.isCompleted());
                            return n;
                        }
                ).findFirst();
        return updatedTaskDTOOpt;

    }

    @Override
    public boolean deleteTask(Integer id) {
        logger.info("Inside the delete task");
        Optional<TaskDTO> element = taskDTO.stream().filter(n -> Objects.equals(n.getId(), id)).findFirst();
        if (element.isPresent()) {
            taskDTO.remove(element.get());
            return true;
        }
        return false;
    }
}
