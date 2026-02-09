package org.example.taskmgmtapi.service;

import org.example.taskmgmtapi.domain.Task;
import org.example.taskmgmtapi.domain.TaskPriority;
import org.example.taskmgmtapi.domain.TaskStatus;

import java.util.List;

public interface TaskService {

    Task createTask(Task task);

    Task getTaskById(Long id);

    List<Task> getAllTasks();

    List<Task> getTasksByStatus(TaskStatus status);

    List<Task> getTasksByPriority(TaskPriority priority);

    Task updateTask(Long id, Task task);

    void deleteTask(Long id);
}
