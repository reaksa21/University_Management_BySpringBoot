package myjava.university_management_system.repository;

import myjava.university_management_system.model.academic.Score;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScoreRepository extends JpaRepository<Score, Long> {

    List<Score> findByEnrollmentIdOrderByScoreIdAsc(Long enrollmentId);

    List<Score> findByAssessmentConfigIdOrderByScoreIdAsc(Long assessmentConfigId);

    List<Score> findAllByOrderByScoreIdDesc();

    List<Score> findByEnrollmentIdAndAssessmentConfigId(Long enrollmentId, Long assessmentConfigId);
}