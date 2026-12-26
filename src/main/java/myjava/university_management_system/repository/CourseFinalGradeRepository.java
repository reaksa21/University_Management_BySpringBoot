package myjava.university_management_system.repository;

import myjava.university_management_system.model.academic.CourseFinalGrade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CourseFinalGradeRepository extends JpaRepository<CourseFinalGrade, Long> {

    List<CourseFinalGrade> findAllByOrderByFinalGradeIdDesc();

    List<CourseFinalGrade> findByCourseAssignmentIdOrderByFinalGradeIdAsc(Long courseAssignmentId);

    Optional<CourseFinalGrade> findByEnrollmentIdAndCourseAssignmentId(Long enrollmentId, Long courseAssignmentId);
}