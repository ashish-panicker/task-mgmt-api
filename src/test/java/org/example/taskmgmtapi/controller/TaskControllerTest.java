package org.example.taskmgmtapi.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.taskmgmtapi.domain.Task;
import org.example.taskmgmtapi.domain.TaskPriority;
import org.example.taskmgmtapi.domain.TaskStatus;
import org.example.taskmgmtapi.dro.TaskCreateRequest;
import org.example.taskmgmtapi.service.TaskService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TaskController.class)
class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private TaskService taskService;

    @Test
    @DisplayName("POST /api/tasks - create task")
    void shouldCreateTask() throws Exception {

        TaskCreateRequest request =
                new TaskCreateRequest("Controller Test", "Testing POST API", TaskPriority.HIGH);

        Task savedTask = Task.builder()
                .id(1L)
                .title("Controller Test")
                .description("Testing POST API")
                .priority(TaskPriority.HIGH)
                .status(TaskStatus.TODO)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        when(taskService.createTask(any(Task.class))).thenReturn(savedTask);

        mockMvc.perform(post("/api/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Controller Test"))
                .andExpect(jsonPath("$.priority").value("HIGH"));
    }

    @Test
    @DisplayName("POST /api/tasks - validation error")
    void shouldFailValidationWhenTitleMissing() throws Exception {

        TaskCreateRequest request =
                new TaskCreateRequest("", "Invalid task", TaskPriority.LOW);

        mockMvc.perform(post("/api/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.title").exists());
    }

    @Test
    @DisplayName("GET /api/tasks - get all tasks")
    void shouldReturnAllTasks() throws Exception {

        Task task1 = Task.builder()
                .id(1L)
                .title("Task 1")
                .priority(TaskPriority.LOW)
                .status(TaskStatus.TODO)
                .build();

        Task task2 = Task.builder()
                .id(2L)
                .title("Task 2")
                .priority(TaskPriority.HIGH)
                .status(TaskStatus.IN_PROGRESS)
                .build();

        when(taskService.getAllTasks()).thenReturn(List.of(task1, task2));

        mockMvc.perform(get("/api/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(2));
    }


    @Test
    @DisplayName("GET /api/tasks/{id} - success")
    void shouldReturnTaskById() throws Exception {

        Task task = Task.builder()
                .id(1L)
                .title("Single Task")
                .priority(TaskPriority.MEDIUM)
                .status(TaskStatus.TODO)
                .build();

        when(taskService.getTaskById(1L)).thenReturn(task);

        mockMvc.perform(get("/api/tasks/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Single Task"));
    }

    @Test
    @DisplayName("DELETE /api/tasks/{id}")
    void shouldDeleteTask() throws Exception {

        mockMvc.perform(delete("/api/tasks/{id}", 1L))
                .andExpect(status().isNoContent());
    }

}