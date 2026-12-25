package myjava.university_management_system.service;

import java.time.LocalDateTime;
import myjava.university_management_system.dto.setting.SettingDtos.UniversitySettingForm;

public interface SettingService {
    UniversitySettingForm getSettingsForm();
    LocalDateTime getLastUpdatedAt();
    void saveSettings(UniversitySettingForm form);
}
