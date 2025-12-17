package org.example.schedulertgappbackend.controller;

import lombok.RequiredArgsConstructor;
import org.example.schedulertgappbackend.dto.UserRequest;
import org.example.schedulertgappbackend.entity.User;
import org.example.schedulertgappbackend.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class UserController {
    
    private final UserService userService;
    
    @PostMapping("/init")
    public ResponseEntity<Map<String, Object>> initUser(@RequestBody UserRequest request) {
        User user = userService.getOrCreateUser(request);
        
        return ResponseEntity.ok(Map.of(
                "telegramId", user.getTelegramId(),
                "firstName", user.getFirstName() != null ? user.getFirstName() : "",
                "lastName", user.getLastName() != null ? user.getLastName() : "",
                "username", user.getUsername() != null ? user.getUsername() : "",
                "createdAt", user.getCreatedAt().toString()
        ));
    }
}