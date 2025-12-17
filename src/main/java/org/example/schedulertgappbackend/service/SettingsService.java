package org.example.schedulertgappbackend.service;

import lombok.RequiredArgsConstructor;
import org.example.schedulertgappbackend.dto.SettingsRequest;
import org.example.schedulertgappbackend.dto.SettingsResponse;
import org.example.schedulertgappbackend.entity.User;
import org.example.schedulertgappbackend.entity.UserSettings;
import org.example.schedulertgappbackend.repository.UserSettingsRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class SettingsService {
    
    private final UserSettingsRepository settingsRepository;
    private final UserService userService;
    
    @Transactional(readOnly = true)
    public SettingsResponse getSettings(Long telegramId) {
        User user = userService.findByTelegramId(telegramId);
        UserSettings settings = user.getSettings();
        
        if (settings == null) {
            settings = createDefaultSettings(user);
        }
        
        return SettingsResponse.fromEntity(settings);
    }
    
    @Transactional
    public SettingsResponse updateSettings(Long telegramId, SettingsRequest request) {
        User user = userService.findByTelegramId(telegramId);
        UserSettings settings = user.getSettings();
        
        if (settings == null) {
            settings = createDefaultSettings(user);
        }
        
        if (request.getTheme() != null) {
            settings.setTheme(request.getTheme());
        }
        if (request.getLanguage() != null) {
            settings.setLanguage(request.getLanguage());
        }
        if (request.getNotificationsEnabled() != null) {
            settings.setNotificationsEnabled(request.getNotificationsEnabled());
        }
        
        settings = settingsRepository.save(settings);
        return SettingsResponse.fromEntity(settings);
    }
    
    private UserSettings createDefaultSettings(User user) {
        UserSettings settings = UserSettings.builder()
                .user(user)
                .theme(UserSettings.Theme.DARK)
                .language("ru")
                .notificationsEnabled(true)
                .build();
        return settingsRepository.save(settings);
    }
}