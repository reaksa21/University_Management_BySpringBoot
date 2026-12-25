package myjava.university_management_system.repository;

import java.util.Optional;
import myjava.university_management_system.model.setting.UniversitySetting;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UniversitySettingRepository extends JpaRepository<UniversitySetting, Integer> {
    Optional<UniversitySetting> findFirstByOrderBySettingIdAsc();
}
