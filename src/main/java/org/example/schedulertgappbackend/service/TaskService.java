package org.example.schedulertgappbackend.service;

import lombok.RequiredArgsConstructor;
import org.example.schedulertgappbackend.dto.StatsResponse;
import org.example.schedulertgappbackend.dto.TaskRequest;
import org.example.schedulertgappbackend.dto.TaskResponse;
import org.example.schedulertgappbackend.entity.Task;
import org.example.schedulertgappbackend.entity.User;
import org.example.schedulertgappbackend.repository.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TaskService {
    
    private final TaskRepository taskRepository;
    private final UserService userService;
    
    @Transactional(readOnly = true)
    public List<TaskResponse> getTasksByUser(Long telegramId) {
        return taskRepository.findByUserTelegramIdOrderByCreatedAtDesc(telegramId)
                .stream()
                .map(TaskResponse::fromEntity)
                .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public TaskResponse getTask(Long telegramId, Long taskId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        
        if (!task.getUser().getTelegramId().equals(telegramId)) {
            throw new RuntimeException("Access denied");
        }
        
        return TaskResponse.fromEntity(task);
    }
    
    @Transactional
    public TaskResponse createTask(Long telegramId, TaskRequest request) {
        User user = userService.findByTelegramId(telegramId);
        
        Task task = Task.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .dueDate(request.getDueDate())
                .priority(request.getPriority() != null ? request.getPriority() : Task.Priority.MEDIUM)
                .completed(false)
                .user(user)
                .build();
        
        task = taskRepository.save(task);
        return TaskResponse.fromEntity(task);
    }
    
    @Transactional
    public TaskResponse updateTask(Long telegramId, Long taskId, TaskRequest request) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        
        if (!task.getUser().getTelegramId().equals(telegramId)) {
            throw new RuntimeException("Access denied");
        }
        
        if (request.getTitle() != null) {
            task.setTitle(request.getTitle());
        }
        if (request.getDescription() != null) {
            task.setDescription(request.getDescription());
        }
        if (request.getDueDate() != null) {
            task.setDueDate(request.getDueDate());
        }
        if (request.getPriority() != null) {
            task.setPriority(request.getPriority());
        }
        if (request.getCompleted() != null) {
            task.setCompleted(request.getCompleted());
        }
        
        task = taskRepository.save(task);
        return TaskResponse.fromEntity(task);
    }
    
    @Transactional
    public TaskResponse toggleTask(Long telegramId, Long taskId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        
        if (!task.getUser().getTelegramId().equals(telegramId)) {
            throw new RuntimeException("Access denied");
        }
        
        task.setCompleted(!task.isCompleted());
        task = taskRepository.save(task);
        return TaskResponse.fromEntity(task);
    }
    
    @Transactional
    public void deleteTask(Long telegramId, Long taskId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        
        if (!task.getUser().getTelegramId().equals(telegramId)) {
            throw new RuntimeException("Access denied");
        }
        
        taskRepository.delete(task);
    }
    
    @Transactional(readOnly = true)
    public StatsResponse getStats(Long telegramId) {
        return StatsResponse.builder()
                .total(taskRepository.countTotalByUser(telegramId))
                .completed(taskRepository.countCompletedByUser(telegramId))
                .pending(taskRepository.countPendingByUser(telegramId))
                .build();
    }
}