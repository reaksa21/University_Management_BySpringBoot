package myjava.university_management_system.repository;

import myjava.university_management_system.model.academic.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {

    List<Course> findByProgramIdOrderByCourseCodeAsc(Long programId);

    List<Course> findByIsActiveTrueOrderByCourseCodeAsc();

    boolean existsByCourseCode(String courseCode);
}