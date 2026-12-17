package com.example.controller;

import com.example.model.TaskDTO;
import com.example.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.logging.Logger;

@RestController
@RequestMapping("/api")
public class TaskController {

    private final TaskService taskService;
    Logger logger = Logger.getLogger(TaskController.class.getName());

    @Autowired
    public TaskController(@Qualifier("taskServiceImpl2") TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/tasks")
    public ResponseEntity<List<TaskDTO>> getTasks() {
        logger.info("Inside the get tasks");
        return new ResponseEntity<>(taskService.getAllTasks(), HttpStatus.OK);
    }

    @PostMapping("/tasks")
    public ResponseEntity<TaskDTO> createTask(@RequestBody TaskDTO taskDTO) {
        logger.info("Inside the create task");
        return new ResponseEntity<>(taskService.createTask(taskDTO), HttpStatus.CREATED);
    }

    @GetMapping("/tasks/{id}")
    public ResponseEntity<TaskDTO> getTaskById(@PathVariable Integer id) {
        logger.info("Inside the get task by id");

        Optional<TaskDTO> taskOpt = taskService.getTaskById(id);
        if (taskOpt.isPresent()) {
            return new ResponseEntity<>(taskOpt.get(), HttpStatus.OK);
        } else {
            return ResponseEntity.notFound().build();
        }

    }

    @DeleteMapping("/tasks/{id}")
    public ResponseEntity<String> deleteTaskById(@PathVariable Integer id) {
        if (taskService.deleteTask(id)) {
            return new ResponseEntity<>("Task deleted successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Task Not found", HttpStatus.NOT_FOUND);
        }

    }

    @PutMapping("/tasks/{id}")
    public ResponseEntity<TaskDTO> updateTaskById(@PathVariable Integer id, @RequestBody TaskDTO taskDTO) {
        Optional<TaskDTO> updatedTaskDTO = taskService.updateTask(id, taskDTO);
        if (updatedTaskDTO.isPresent()) {
            return new ResponseEntity<>(updatedTaskDTO.get(), HttpStatus.OK);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

}
