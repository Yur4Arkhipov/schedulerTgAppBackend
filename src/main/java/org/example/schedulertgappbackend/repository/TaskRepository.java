package org.example.schedulertgappbackend.repository;

import org.example.schedulertgappbackend.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    
    List<Task> findByUserTelegramIdOrderByCreatedAtDesc(Long telegramId);
    
    List<Task> findByUserTelegramIdAndCompletedOrderByCreatedAtDesc(Long telegramId, boolean completed);
    
    List<Task> findByUserTelegramIdAndDueDateOrderByPriorityDesc(Long telegramId, LocalDate dueDate);
    
    @Query("SELECT COUNT(t) FROM Task t WHERE t.user.telegramId = :telegramId AND t.completed = true")
    long countCompletedByUser(@Param("telegramId") Long telegramId);

    @Query("SELECT COUNT(t) FROM Task t WHERE t.user.telegramId = :telegramId AND t.completed = false")
    long countPendingByUser(@Param("telegramId") Long telegramId);

    @Query("SELECT COUNT(t) FROM Task t WHERE t.user.telegramId = :telegramId")
    long countTotalByUser(@Param("telegramId") Long telegramId);
}