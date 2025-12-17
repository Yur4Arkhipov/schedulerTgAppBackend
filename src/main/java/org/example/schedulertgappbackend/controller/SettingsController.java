package org.example.schedulertgappbackend.controller;

import lombok.RequiredArgsConstructor;
import org.example.schedulertgappbackend.dto.SettingsRequest;
import org.example.schedulertgappbackend.dto.SettingsResponse;
import org.example.schedulertgappbackend.service.SettingsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users/{telegramId}/settings")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class SettingsController {
    
    private final SettingsService settingsService;
    
    @GetMapping
    public ResponseEntity<SettingsResponse> getSettings(@PathVariable Long telegramId) {
        return ResponseEntity.ok(settingsService.getSettings(telegramId));
    }
    
    @PutMapping
    public ResponseEntity<SettingsResponse> updateSettings(
            @PathVariable Long telegramId,
            @RequestBody SettingsRequest request) {
        return ResponseEntity.ok(settingsService.updateSettings(telegramId, request));
    }
}