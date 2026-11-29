package com.example.taskmanager.service;

import com.example.taskmanager.dto.TaskRequest;
import com.example.taskmanager.model.Task;
import com.example.taskmanager.model.User;
import com.example.taskmanager.repository.TaskRepository;
import com.example.taskmanager.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public TaskService(TaskRepository taskRepository, UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    // Вспомогательный метод: получить текущего пользователя из токена
    private User getCurrentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public List<Task> getAllTasksForCurrentUser() {
        return taskRepository.findAllByUser(getCurrentUser());
    }

    public Task createTask(TaskRequest request) {
        Task task = Task.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .completed(false) // По умолчанию задача не выполнена
                .createdAt(LocalDateTime.now())
                .user(getCurrentUser()) // Привязываем к текущему пользователю
                .build();
        return taskRepository.save(task);
    }
        // Отметить задачу как выполненную/невыполненную
    public Task toggleTaskCompletion(Long taskId) {
        User currentUser = getCurrentUser();
        Task task = taskRepository.findByIdAndUser(taskId, currentUser)
                .orElseThrow(() -> new RuntimeException("Task not found or you don't have permission"));
        
        task.setCompleted(!task.isCompleted()); // Переключаем статус
        return taskRepository.save(task);
    }

    // Удалить задачу
    public void deleteTask(Long taskId) {
        User currentUser = getCurrentUser();
        Task task = taskRepository.findByIdAndUser(taskId, currentUser)
                .orElseThrow(() -> new RuntimeException("Task not found or you don't have permission"));
        
        taskRepository.delete(task);
    }
}