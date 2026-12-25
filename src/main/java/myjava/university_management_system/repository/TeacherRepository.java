package myjava.university_management_system.repository;

import java.util.List;
import java.util.Optional;
import myjava.university_management_system.model.people.Teacher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface TeacherRepository extends JpaRepository<Teacher, Long> {

    boolean existsByTeacherCodeIgnoreCase(String teacherCode);

    boolean existsByEmployee_EmployeeId(Long employeeId);

    @Query("SELECT t.teacherCode FROM Teacher t")
    List<String> findAllTeacherCodes();

    @Query("""
        SELECT t FROM Teacher t
        JOIN FETCH t.employee e
        JOIN FETCH e.department d
        WHERE t.teacherId = :id
        """)
    Optional<Teacher> findByIdWithDetails(@Param("id") Long id);

    @Query(
        value = """
            SELECT t FROM Teacher t
            JOIN FETCH t.employee e
            JOIN FETCH e.department d
            WHERE (:q IS NULL OR :q = ''
                   OR LOWER(t.teacherCode) LIKE LOWER(CONCAT('%', :q, '%'))
                   OR LOWER(e.employeeCode) LIKE LOWER(CONCAT('%', :q, '%'))
                   OR LOWER(e.fullName) LIKE LOWER(CONCAT('%', :q, '%'))
                   OR LOWER(COALESCE(e.fullNameKh, '')) LIKE LOWER(CONCAT('%', :q, '%'))
                   OR LOWER(COALESCE(t.specialization, '')) LIKE LOWER(CONCAT('%', :q, '%'))
                   OR LOWER(COALESCE(t.academicRank, '')) LIKE LOWER(CONCAT('%', :q, '%'))
                   OR LOWER(d.departmentName) LIKE LOWER(CONCAT('%', :q, '%')))
            """,
        countQuery = """
            SELECT COUNT(t) FROM Teacher t
            JOIN t.employee e
            JOIN e.department d
            WHERE (:q IS NULL OR :q = ''
                   OR LOWER(t.teacherCode) LIKE LOWER(CONCAT('%', :q, '%'))
                   OR LOWER(e.employeeCode) LIKE LOWER(CONCAT('%', :q, '%'))
                   OR LOWER(e.fullName) LIKE LOWER(CONCAT('%', :q, '%'))
                   OR LOWER(COALESCE(e.fullNameKh, '')) LIKE LOWER(CONCAT('%', :q, '%'))
                   OR LOWER(COALESCE(t.specialization, '')) LIKE LOWER(CONCAT('%', :q, '%'))
                   OR LOWER(COALESCE(t.academicRank, '')) LIKE LOWER(CONCAT('%', :q, '%'))
                   OR LOWER(d.departmentName) LIKE LOWER(CONCAT('%', :q, '%')))
            """
    )
    Page<Teacher> search(@Param("q") String q, Pageable pageable);
}
