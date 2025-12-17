package org.example.schedulertgappbackend.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.schedulertgappbackend.dto.StatsResponse;
import org.example.schedulertgappbackend.dto.TaskRequest;
import org.example.schedulertgappbackend.dto.TaskResponse;
import org.example.schedulertgappbackend.service.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users/{telegramId}/tasks")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class TaskController {
    
    private final TaskService taskService;
    
    @GetMapping
    public ResponseEntity<List<TaskResponse>> getTasks(@PathVariable Long telegramId) {
        return ResponseEntity.ok(taskService.getTasksByUser(telegramId));
    }
    
    @GetMapping("/{taskId}")
    public ResponseEntity<TaskResponse> getTask(
            @PathVariable Long telegramId,
            @PathVariable Long taskId) {
        return ResponseEntity.ok(taskService.getTask(telegramId, taskId));
    }
    
    @PostMapping
    public ResponseEntity<TaskResponse> createTask(
            @PathVariable Long telegramId,
            @Valid @RequestBody TaskRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(taskService.createTask(telegramId, request));
    }
    
    @PutMapping("/{taskId}")
    public ResponseEntity<TaskResponse> updateTask(
            @PathVariable Long telegramId,
            @PathVariable Long taskId,
            @RequestBody TaskRequest request) {
        return ResponseEntity.ok(taskService.updateTask(telegramId, taskId, request));
    }
    
    @PatchMapping("/{taskId}/toggle")
    public ResponseEntity<TaskResponse> toggleTask(
            @PathVariable Long telegramId,
            @PathVariable Long taskId) {
        return ResponseEntity.ok(taskService.toggleTask(telegramId, taskId));
    }
    
    @DeleteMapping("/{taskId}")
    public ResponseEntity<Void> deleteTask(
            @PathVariable Long telegramId,
            @PathVariable Long taskId) {
        taskService.deleteTask(telegramId, taskId);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/stats")
    public ResponseEntity<StatsResponse> getStats(@PathVariable Long telegramId) {
        return ResponseEntity.ok(taskService.getStats(telegramId));
    }
}