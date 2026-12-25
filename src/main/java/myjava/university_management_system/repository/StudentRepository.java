package myjava.university_management_system.repository;

import java.util.List;
import java.util.Optional;
import myjava.university_management_system.model.people.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface StudentRepository extends JpaRepository<Student, Long> {

    @Query(
        value = """
            SELECT s FROM Student s
            JOIN FETCH s.program p
            WHERE (:q = ''
                   OR LOWER(s.studentCode) LIKE LOWER(CONCAT('%', :q, '%'))
                   OR LOWER(s.fullName)    LIKE LOWER(CONCAT('%', :q, '%'))
                   OR LOWER(COALESCE(s.fullNameKh, '')) LIKE LOWER(CONCAT('%', :q, '%')))
            """,
        countQuery = """
            SELECT COUNT(s) FROM Student s
            WHERE (:q = ''
                   OR LOWER(s.studentCode) LIKE LOWER(CONCAT('%', :q, '%'))
                   OR LOWER(s.fullName)    LIKE LOWER(CONCAT('%', :q, '%'))
                   OR LOWER(COALESCE(s.fullNameKh, '')) LIKE LOWER(CONCAT('%', :q, '%')))
            """
    )
    Page<Student> search(@Param("q") String q, Pageable pageable);

    @Query("SELECT s FROM Student s JOIN FETCH s.program WHERE s.studentId = :id")
    Optional<Student> findByIdWithProgram(@Param("id") Long id);

    @Query("SELECT s.studentCode FROM Student s")
    List<String> findAllStudentCodes();

    boolean existsByStudentCodeIgnoreCase(String studentCode);

    long countByProgram_ProgramId(Long programId);
}
