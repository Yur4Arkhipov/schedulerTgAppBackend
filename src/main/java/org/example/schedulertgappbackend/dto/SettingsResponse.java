package org.example.schedulertgappbackend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.schedulertgappbackend.entity.UserSettings;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SettingsResponse {
    
    private UserSettings.Theme theme;
    private String language;
    private boolean notificationsEnabled;
    
    public static SettingsResponse fromEntity(UserSettings settings) {
        return SettingsResponse.builder()
                .theme(settings.getTheme())
                .language(settings.getLanguage())
                .notificationsEnabled(settings.isNotificationsEnabled())
                .build();
    }
}