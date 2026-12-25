package myjava.university_management_system.service.impl;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.temporal.ChronoUnit;
import java.util.Locale;
import myjava.university_management_system.dto.setting.SettingDtos.UniversitySettingForm;
import myjava.university_management_system.enums.CurrencyCode;
import myjava.university_management_system.model.auth.User;
import myjava.university_management_system.model.setting.UniversitySetting;
import myjava.university_management_system.repository.UniversitySettingRepository;
import myjava.university_management_system.repository.UserRepository;
import myjava.university_management_system.service.SettingService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SettingServiceImpl implements SettingService {

    private static final int SINGLETON_ID = 1;

    private final UniversitySettingRepository settingRepository;
    private final UserRepository userRepository;

    public SettingServiceImpl(UniversitySettingRepository settingRepository,
                              UserRepository userRepository) {
        this.settingRepository = settingRepository;
        this.userRepository = userRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public UniversitySettingForm getSettingsForm() {
        UniversitySetting s = settingRepository.findById(SINGLETON_ID)
                .orElseGet(UniversitySetting::createDefault);

        UniversitySettingForm f = new UniversitySettingForm();
        f.setUniversityName(s.getUniversityName());
        f.setUniversityShortName(s.getUniversityShortName());
        f.setLogoPath(s.getLogoPath());
        f.setPhone(s.getPhone());
        f.setEmail(s.getEmail());
        f.setWebsite(s.getWebsite());
        f.setAddress(s.getAddress());
        f.setCurrentAcademicYearId(s.getCurrentAcademicYearId());
        f.setCurrentSemesterId(s.getCurrentSemesterId());
        f.setDefaultCurrency(s.getDefaultCurrency() != null ? s.getDefaultCurrency() : CurrencyCode.USD);
        f.setUsdToKhrRate(s.getUsdToKhrRate());
        f.setDefaultTuitionDueDays(s.getDefaultTuitionDueDays());
        f.setLatePenaltyPercent(s.getLatePenaltyPercent());
        f.setStandardWorkingDays(s.getStandardWorkingDays());
        f.setStandardHoursPerDay(s.getStandardHoursPerDay());
        f.setOtRateMultiplier(s.getOtRateMultiplier());
        f.setLateToAbsentRatio(s.getLateToAbsentRatio());
        f.setExcusedCountsInAttendance(Boolean.TRUE.equals(s.getExcusedCountsInAttendance()));
        f.setGpaRetakePolicy(s.getGpaRetakePolicy());
        return f;
    }

    @Override
    @Transactional(readOnly = true)
    public LocalDateTime getLastUpdatedAt() {
        return settingRepository.findById(SINGLETON_ID)
                .map(UniversitySetting::getUpdatedAt)
                .orElse(null);
    }

    @Override
    @Transactional
    public void saveSettings(UniversitySettingForm form) {
        UniversitySetting s = settingRepository.findById(SINGLETON_ID)
                .orElseGet(UniversitySetting::createDefault);

        s.setSettingId(SINGLETON_ID);
        s.setUniversityName(form.getUniversityName().trim());
        s.setUniversityShortName(trimToNull(form.getUniversityShortName()));
        s.setLogoPath(trimToNull(form.getLogoPath()));
        s.setPhone(trimToNull(form.getPhone()));
        s.setEmail(trimToNull(form.getEmail()));
        s.setWebsite(trimToNull(form.getWebsite()));
        s.setAddress(trimToNull(form.getAddress()));
        // Preserve currentAcademicYearId and currentSemesterId until P4 selectors are added.
        s.setDefaultCurrency(form.getDefaultCurrency());
        s.setUsdToKhrRate(form.getUsdToKhrRate());
        s.setDefaultTuitionDueDays(form.getDefaultTuitionDueDays());
        s.setLatePenaltyPercent(form.getLatePenaltyPercent());
        s.setStandardWorkingDays(form.getStandardWorkingDays());
        s.setStandardHoursPerDay(form.getStandardHoursPerDay());
        s.setOtRateMultiplier(form.getOtRateMultiplier());
        s.setLateToAbsentRatio(form.getLateToAbsentRatio());
        s.setExcusedCountsInAttendance(form.isExcusedCountsInAttendance());
        s.setGpaRetakePolicy(form.getGpaRetakePolicy().trim().toUpperCase(Locale.ROOT));
        s.setUpdatedAt(LocalDateTime.now(ZoneOffset.UTC).truncatedTo(ChronoUnit.SECONDS));
        s.setUpdatedBy(resolveCurrentUserId());

        settingRepository.save(s);
    }

    private Long resolveCurrentUserId() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated() || auth.getName() == null) {
            return null;
        }
        return userRepository.findByUsernameWithRole(auth.getName())
                .map(User::getUserId)
                .orElse(null);
    }

    private String trimToNull(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
}
