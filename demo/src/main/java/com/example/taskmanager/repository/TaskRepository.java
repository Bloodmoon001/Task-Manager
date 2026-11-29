package com.example.taskmanager.repository;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    // Найти все задачи конкретного пользователя
    List<Task> findAllByUser(User user);
    // Найти задачу по ID, но только если она принадлежит конкретному пользователю (для безопасности)
    Optional<Task> findByIdAndUser(Long id, User user);
}