package myjava.university_management_system.repository;

import myjava.university_management_system.model.academic.ClassSection;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClassSectionRepository extends JpaRepository<ClassSection, Long> {

    List<ClassSection> findBySemesterIdOrderBySectionCodeAsc(Long semesterId);

    List<ClassSection> findByAcademicYearIdAndSemesterIdOrderBySectionCodeAsc(Long academicYearId, Long semesterId);

    boolean existsBySectionCode(String sectionCode);
}