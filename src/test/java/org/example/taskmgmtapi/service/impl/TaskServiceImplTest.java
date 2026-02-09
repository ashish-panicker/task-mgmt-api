package org.example.taskmgmtapi.service.impl;

import org.example.taskmgmtapi.domain.Task;
import org.example.taskmgmtapi.domain.TaskPriority;
import org.example.taskmgmtapi.domain.TaskStatus;
import org.example.taskmgmtapi.exception.TaskNotFoundException;
import org.example.taskmgmtapi.repository.TaskRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceImplTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskServiceImpl taskService;

    @Test
    @DisplayName("Should create a task successfully")
    void shouldCreateTask() {

        Task task = Task.builder()
                .title("Write Service Tests")
                .priority(TaskPriority.HIGH)
                .status(TaskStatus.TODO)
                .build();

        when(taskRepository.save(any(Task.class))).thenReturn(task);

        Task savedTask = taskService.createTask(task);

        assertThat(savedTask).isNotNull();
        assertThat(savedTask.getTitle()).isEqualTo("Write Service Tests");

        verify(taskRepository, times(1)).save(task);
    }

    @Test
    @DisplayName("Should return task when task exists")
    void shouldReturnTaskById() {

        Task task = Task.builder()
                .id(1L)
                .title("Existing Task")
                .priority(TaskPriority.MEDIUM)
                .status(TaskStatus.TODO)
                .build();

        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));

        Task foundTask = taskService.getTaskById(1L);

        assertThat(foundTask.getId()).isEqualTo(1L);
        assertThat(foundTask.getTitle()).isEqualTo("Existing Task");
    }

    @Test
    @DisplayName("Should throw exception when task not found")
    void shouldThrowExceptionWhenTaskNotFound() {

        when(taskRepository.findById(1L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> taskService.getTaskById(1L))
                .isInstanceOf(TaskNotFoundException.class)
                .hasMessageContaining("Task not found");

        verify(taskRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("Should return all tasks")
    void shouldReturnAllTasks() {

        Task task1 = Task.builder().title("Task 1").priority(TaskPriority.LOW).status(TaskStatus.TODO).build();
        Task task2 = Task.builder().title("Task 2").priority(TaskPriority.HIGH).status(TaskStatus.IN_PROGRESS).build();

        when(taskRepository.findAll()).thenReturn(List.of(task1, task2));

        List<Task> tasks = taskService.getAllTasks();

        assertThat(tasks).hasSize(2);
    }

    @Test
    @DisplayName("Should update existing task")
    void shouldUpdateTask() {

        Task existingTask = Task.builder()
                .id(1L)
                .title("Old Title")
                .priority(TaskPriority.LOW)
                .status(TaskStatus.TODO)
                .build();

        Task updatedTask = Task.builder()
                .title("New Title")
                .priority(TaskPriority.HIGH)
                .status(TaskStatus.IN_PROGRESS)
                .build();

        when(taskRepository.findById(1L)).thenReturn(Optional.of(existingTask));
        when(taskRepository.save(any(Task.class))).thenReturn(existingTask);

        Task result = taskService.updateTask(1L, updatedTask);

        assertThat(result.getTitle()).isEqualTo("New Title");
        assertThat(result.getPriority()).isEqualTo(TaskPriority.HIGH);
    }

    @Test
    @DisplayName("Should delete task")
    void shouldDeleteTask() {

        Task task = Task.builder()
                .id(1L)
                .title("Delete Task")
                .priority(TaskPriority.MEDIUM)
                .status(TaskStatus.TODO)
                .build();

        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));
        doNothing().when(taskRepository).delete(task);

        taskService.deleteTask(1L);

        verify(taskRepository, times(1)).delete(task);
    }


}