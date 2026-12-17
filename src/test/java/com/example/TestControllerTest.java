package com.example;

import com.example.controller.TaskController;
import com.example.model.TaskDTO;
import com.example.service.TaskService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TaskController.class)
class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TaskService taskService;

    private TaskDTO buildTask(Integer id, String name, boolean completed) {
        TaskDTO task = new TaskDTO();
        task.setId(id);
        task.setName(name);
        task.setCompleted(completed);
        return task;
    }

    @Test
    void getTasks_returns200AndList() throws Exception {
        when(taskService.getAllTasks()).thenReturn(List.of(buildTask(1, "Learn JPA", false)));

        mockMvc.perform(get("/api/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name").value("Learn JPA"))
                .andExpect(jsonPath("$[0].completed").value(false));
    }

    @Test
    void createTask_returns201AndCreatedTask() throws Exception {
        TaskDTO task = buildTask(1, "Learn JPA", false);
        when(taskService.createTask(any(TaskDTO.class))).thenReturn(task);

        mockMvc.perform(post("/api/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "id": 1,
                                    "name": "Learn JPA",
                                    "completed": false
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Learn JPA"));
    }

    @Test
    void getTaskById_whenFound_returns200() throws Exception {
        when(taskService.getTaskById(1)).thenReturn(Optional.of(buildTask(1, "Learn JPA", false)));

        mockMvc.perform(get("/api/tasks/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Learn JPA"));
    }

    @Test
    void getTaskById_whenNotFound_returns404() throws Exception {
        when(taskService.getTaskById(99)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/tasks/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void updateTaskById_whenFound_returns200() throws Exception {
        TaskDTO updated = buildTask(1, "Updated Task", true);
        when(taskService.updateTask(eq(1), any(TaskDTO.class))).thenReturn(Optional.of(updated));

        mockMvc.perform(put("/api/tasks/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "id": 1,
                                    "name": "Updated Task",
                                    "completed": true
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Updated Task"))
                .andExpect(jsonPath("$.completed").value(true));
    }

    @Test
    void updateTaskById_whenNotFound_returns404() throws Exception {
        when(taskService.updateTask(eq(99), any(TaskDTO.class))).thenReturn(Optional.empty());

        mockMvc.perform(put("/api/tasks/99")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "id": 99,
                                    "name": "Updated Task",
                                    "completed": true
                                }
                                """))
                .andExpect(status().isNotFound());
    }

    @Test
    void deleteTaskById_whenFound_returns200() throws Exception {
        when(taskService.deleteTask(1)).thenReturn(true);

        mockMvc.perform(delete("/api/tasks/1"))
                .andExpect(status().isOk())
                .andExpect(content().string("Task deleted successfully"));
    }

    @Test
    void deleteTaskById_whenNotFound_returns404() throws Exception {
        when(taskService.deleteTask(99)).thenReturn(false);

        mockMvc.perform(delete("/api/tasks/99"))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Task Not found"));
    }
}
