package com.example;


import com.example.model.TaskDTO;
import com.example.service.TaskServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class TaskServiceImplTest {

    private TaskServiceImpl taskService;

    @BeforeEach
    void setUp() {
        taskService = new TaskServiceImpl();
    }

    private TaskDTO buildTask(Integer id, String name, boolean completed) {
        TaskDTO task = new TaskDTO();
        task.setId(id);
        task.setName(name);
        task.setCompleted(completed);
        return task;
    }

    @Test
    void createTask_andGetAllTasks_returnsCreatedTask() {
        TaskDTO task = buildTask(1, "Learn JPA", false);

        TaskDTO created = taskService.createTask(task);
        List<TaskDTO> allTasks = taskService.getAllTasks();

        assertEquals(1, created.getId());
        assertEquals("Learn JPA", created.getName());
        assertFalse(created.isCompleted());
        assertEquals(1, allTasks.size());
    }

    @Test
    void getTaskById_whenExists_returnsTask() {
        taskService.createTask(buildTask(1, "Write tests", false));

        Optional<TaskDTO> result = taskService.getTaskById(1);

        assertTrue(result.isPresent());
        assertEquals("Write tests", result.get().getName());
    }

    @Test
    void getTaskById_whenNotExists_returnsEmpty() {
        Optional<TaskDTO> result = taskService.getTaskById(99);

        assertTrue(result.isEmpty());
    }

    @Test
    void updateTask_whenExists_updatesFields() {
        taskService.createTask(buildTask(1, "Old name", false));
        TaskDTO updatePayload = buildTask(1, "New name", true);

        Optional<TaskDTO> updated = taskService.updateTask(1, updatePayload);

        assertTrue(updated.isPresent());
        assertEquals("New name", updated.get().getName());
        assertTrue(updated.get().isCompleted());
    }

    @Test
    void updateTask_whenNotExists_returnsEmpty() {
        TaskDTO updatePayload = buildTask(99, "Ghost task", true);

        Optional<TaskDTO> updated = taskService.updateTask(99, updatePayload);

        assertTrue(updated.isEmpty());
    }

    @Test
    void deleteTask_whenExists_returnsTrueAndRemovesTask() {
        taskService.createTask(buildTask(1, "Delete me", false));

        boolean deleted = taskService.deleteTask(1);

        assertTrue(deleted);
        assertTrue(taskService.getTaskById(1).isEmpty());
    }

    @Test
    void deleteTask_whenNotExists_returnsFalse() {
        boolean deleted = taskService.deleteTask(99);

        assertFalse(deleted);
    }
}
