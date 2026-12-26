package myjava.university_management_system.repository;

import myjava.university_management_system.model.academic.AssessmentConfig;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AssessmentConfigRepository extends JpaRepository<AssessmentConfig, Long> {

    List<AssessmentConfig> findByCourseAssignmentIdOrderByAssessmentConfigIdAsc(Long courseAssignmentId);

    List<AssessmentConfig> findAllByOrderByCourseAssignmentIdAscAssessmentConfigIdAsc();
}