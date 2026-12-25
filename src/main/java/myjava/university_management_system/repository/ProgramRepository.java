package myjava.university_management_system.repository;

import java.util.List;
import myjava.university_management_system.model.academic.Program;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ProgramRepository extends JpaRepository<Program, Long> {

    @Query("SELECT p FROM Program p JOIN FETCH p.department ORDER BY p.programCode ASC")
    List<Program> findAllWithDepartment();

    @Query("SELECT p FROM Program p JOIN FETCH p.department WHERE p.active = true ORDER BY p.programName ASC")
    List<Program> findAllActiveWithDepartment();

    boolean existsByProgramCodeIgnoreCase(String programCode);

    long countByDepartment_DepartmentId(Long departmentId);
}
