package org.example.taskmgmtapi.repository;

import org.example.taskmgmtapi.domain.Task;
import org.example.taskmgmtapi.domain.TaskPriority;
import org.example.taskmgmtapi.domain.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByStatus(TaskStatus status);

    List<Task> findByPriority(TaskPriority priority);
}
