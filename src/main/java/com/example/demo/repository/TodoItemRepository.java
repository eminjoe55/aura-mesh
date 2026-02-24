// src/main/java/com/example/demo/repository/TodoItemRepository.java
package com.example.demo.repository;

import com.example.demo.entity.TodoItem;
import com.example.demo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query; // <-- ADD THIS IMPORT
import java.util.List;
import java.util.Map;                                // <-- ADD THIS IMPORT

public interface TodoItemRepository extends JpaRepository<TodoItem, Long> {

    List<TodoItem> findByUser(User user);

    // --- ADD THIS NEW METHOD ---
    /**
     * This is a custom JPQL (Java Persistence Query Language) query.
     * It groups all completed TodoItems by their 'completedAt' date for a given user,
     * and for each date, it counts how many items there are.
     * The result is a List of Maps, where each Map contains the date and the count.
     * For example: [{date=2025-09-29, count=3}, {date=2025-09-28, count=5}]
     */
    @Query("SELECT t.completedAt AS date, COUNT(t) AS count FROM TodoItem t WHERE t.user = :user AND t.completedAt IS NOT NULL GROUP BY t.completedAt")
    List<Map<String, Object>> countCompletedTasksPerDay(User user);
}