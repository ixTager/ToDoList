package dev.todo.todolist.service;

import dev.todo.todolist.entity.Task;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;

public interface TaskInterface {
    List<Task> getTasks();
    Optional<Task> getTaskById(Long id);
    Task postTask(Task task);
    ResponseEntity<Task> updateTask(Long id, Task task);
    void deleteTask(Long id);
}
