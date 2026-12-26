package myjava.university_management_system.repository;

import java.util.List;
import myjava.university_management_system.model.academic.GradingScale;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GradingScaleRepository extends JpaRepository<GradingScale, Long> {
    List<GradingScale> findAllByOrderByMinScoreDesc();
}