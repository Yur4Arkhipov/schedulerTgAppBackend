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
public class SettingsRequest {
    
    private UserSettings.Theme theme;
    private String language;
    private Boolean notificationsEnabled;
}