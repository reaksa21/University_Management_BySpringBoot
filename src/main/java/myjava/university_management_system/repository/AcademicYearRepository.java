package myjava.university_management_system.repository;

import myjava.university_management_system.model.academic.AcademicYear;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface AcademicYearRepository extends JpaRepository<AcademicYear, Long> {

    List<AcademicYear> findAllByOrderByStartDateDesc();

    boolean existsByYearCodeIgnoreCase(String yearCode);

    Optional<AcademicYear> findByCurrentTrue();

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("UPDATE AcademicYear y SET y.current = false WHERE y.current = true")
    void clearAllCurrent();
}