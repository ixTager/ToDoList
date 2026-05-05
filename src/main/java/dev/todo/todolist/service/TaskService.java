package dev.todo.todolist.service;

import dev.todo.todolist.entity.Task;
import dev.todo.todolist.repository.TaskRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@AllArgsConstructor
public class TaskService implements TaskInterface {
    private TaskRepository taskRepository;

    @Override
    public List<Task> getTasks() {
        return taskRepository.findAll();
    }

    @Override
    public Optional<Task> getTaskById(Long id) {
        return taskRepository.findTaskById(id);
    }

    @Override
    public Task postTask(Task task) {
        return taskRepository.save(task);
    }

    @Override
    @Transactional
    public ResponseEntity<Task> updateTask(Long id, Task task) {
        Optional<Task> neededTask = taskRepository.findTaskById(id);
        if (neededTask.isEmpty()) return ResponseEntity.notFound().build();
        Task searchingTask = neededTask.get();

        searchingTask.setTitle(task.getTitle());
        searchingTask.setDescription(task.getDescription());
        searchingTask.setState(task.getState());

        Task updatedTask = taskRepository.save(searchingTask);
        return ResponseEntity.ok(updatedTask);
    }

    @Override
    @Transactional
    public void deleteTask(Long id) {
        taskRepository.deleteTaskById(id);
    }

}
