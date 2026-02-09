package org.example.taskmgmtapi.repository;

import static org.assertj.core.api.Assertions.assertThat;

import org.example.taskmgmtapi.domain.Task;
import org.example.taskmgmtapi.domain.TaskPriority;
import org.example.taskmgmtapi.domain.TaskStatus;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Profile;

import java.util.List;

@DataJpaTest
class TaskRepositoryTest {

    @Autowired
    private TaskRepository taskRepository;

    @Test
    @DisplayName("Should save and retrieve a task")
    void shouldSaveAndRetrieveTask() {

        Task task = Task.builder()
                .title("Write JPA Tests")
                .description("Test repository layer")
                .priority(TaskPriority.HIGH)
                .status(TaskStatus.TODO)
                .build();

        Task savedTask = taskRepository.save(task);

        Task fetchedTask = taskRepository.findById(savedTask.getId()).orElse(null);

        assertThat(fetchedTask).isNotNull();
        assertThat(fetchedTask.getTitle()).isEqualTo("Write JPA Tests");
        assertThat(fetchedTask.getPriority()).isEqualTo(TaskPriority.HIGH);
    }

    @Test
    @DisplayName("Should find tasks by status")
    void shouldFindTasksByStatus() {

        Task task1 = Task.builder()
                .title("Task 1")
                .priority(TaskPriority.MEDIUM)
                .status(TaskStatus.TODO)
                .build();

        Task task2 = Task.builder()
                .title("Task 2")
                .priority(TaskPriority.HIGH)
                .status(TaskStatus.IN_PROGRESS)
                .build();

        taskRepository.saveAll(List.of(task1, task2));

        List<Task> todoTasks = taskRepository.findByStatus(TaskStatus.TODO);

        assertThat(todoTasks).hasSize(1);
        assertThat(todoTasks.get(0).getTitle()).isEqualTo("Task 1");
    }

    @Test
    @DisplayName("Should find tasks by priority")
    void shouldFindTasksByPriority() {

        Task task1 = Task.builder()
                .title("Low Priority Task")
                .priority(TaskPriority.LOW)
                .status(TaskStatus.TODO)
                .build();

        Task task2 = Task.builder()
                .title("High Priority Task")
                .priority(TaskPriority.HIGH)
                .status(TaskStatus.TODO)
                .build();

        taskRepository.saveAll(List.of(task1, task2));

        List<Task> highPriorityTasks =
                taskRepository.findByPriority(TaskPriority.HIGH);

        assertThat(highPriorityTasks).hasSize(1);
        assertThat(highPriorityTasks.get(0).getTitle())
                .isEqualTo("High Priority Task");
    }

    @Test
    @DisplayName("Should delete a task")
    void shouldDeleteTask() {

        Task task = Task.builder()
                .title("Delete Me")
                .priority(TaskPriority.MEDIUM)
                .status(TaskStatus.TODO)
                .build();

        Task saved = taskRepository.save(task);

        taskRepository.deleteById(saved.getId());

        assertThat(taskRepository.findById(saved.getId())).isEmpty();
    }


}