package myjava.university_management_system.repository;

import myjava.university_management_system.model.academic.Semester;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface SemesterRepository extends JpaRepository<Semester, Long> {

    @Query("SELECT s FROM Semester s JOIN FETCH s.academicYear y ORDER BY y.startDate DESC, s.semesterNo ASC")
    List<Semester> findAllWithAcademicYear();

    boolean existsByAcademicYear_AcademicYearId(Long academicYearId);

    boolean existsByAcademicYear_AcademicYearIdAndSemesterNo(Long academicYearId, Byte semesterNo);

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("UPDATE Semester s SET s.current = false WHERE s.current = true")
    void clearAllCurrent();
}