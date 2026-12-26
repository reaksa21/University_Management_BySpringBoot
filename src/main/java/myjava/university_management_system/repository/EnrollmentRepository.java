package myjava.university_management_system.repository;

import myjava.university_management_system.model.academic.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    List<Enrollment> findBySemesterIdOrderByEnrollmentIdAsc(Long semesterId);

    List<Enrollment> findByClassSectionIdOrderByEnrollmentIdAsc(Long classSectionId);

    List<Enrollment> findByStudentIdOrderByEnrollmentIdAsc(Long studentId);
}