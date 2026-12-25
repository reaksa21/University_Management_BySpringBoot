package myjava.university_management_system.repository;

import java.util.List;
import myjava.university_management_system.model.academic.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
    List<Department> findAllByOrderByDepartmentCodeAsc();
    List<Department> findByActiveTrueOrderByDepartmentNameAsc();
    boolean existsByDepartmentCodeIgnoreCase(String departmentCode);
}
