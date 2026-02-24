package com.example.demo.repository;

import com.example.demo.entity.Habit;
import com.example.demo.entity.HabitCompletion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.Optional;

public interface HabitCompletionRepository extends JpaRepository<HabitCompletion, Long> {
    Optional<HabitCompletion> findByHabitAndCompletionDate(Habit habit, LocalDate date);
}