package myjava.university_management_system.repository;

import myjava.university_management_system.model.academic.CourseAssignment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseAssignmentRepository extends JpaRepository<CourseAssignment, Long> {

    List<CourseAssignment> findBySemesterIdOrderByCourseAssignmentIdAsc(Long semesterId);

    List<CourseAssignment> findByClassSectionIdOrderByCourseAssignmentIdAsc(Long classSectionId);

    List<CourseAssignment> findByTeacherIdOrderByCourseAssignmentIdAsc(Long teacherId);
}