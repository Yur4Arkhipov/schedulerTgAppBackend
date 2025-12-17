package org.example.schedulertgappbackend.service;

import lombok.RequiredArgsConstructor;
import org.example.schedulertgappbackend.dto.UserRequest;
import org.example.schedulertgappbackend.entity.User;
import org.example.schedulertgappbackend.entity.UserSettings;
import org.example.schedulertgappbackend.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {
    
    private final UserRepository userRepository;
    
    @Transactional
    public User getOrCreateUser(UserRequest request) {
        return userRepository.findById(request.getTelegramId())
                .map(user -> updateUser(user, request))
                .orElseGet(() -> createUser(request));
    }
    
    private User updateUser(User user, UserRequest request) {
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setUsername(request.getUsername());
        user.setLanguageCode(request.getLanguageCode());
        return userRepository.save(user);
    }
    
    private User createUser(UserRequest request) {
        User user = User.builder()
                .telegramId(request.getTelegramId())
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .username(request.getUsername())
                .languageCode(request.getLanguageCode())
                .build();
        
        user = userRepository.save(user);
        
        // Create default settings
        UserSettings settings = UserSettings.builder()
                .user(user)
                .theme(UserSettings.Theme.DARK)
                .language(request.getLanguageCode() != null ? request.getLanguageCode() : "ru")
                .notificationsEnabled(true)
                .build();
        
        user.setSettings(settings);
        
        return userRepository.save(user);
    }
    
    public User findByTelegramId(Long telegramId) {
        return userRepository.findById(telegramId)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}