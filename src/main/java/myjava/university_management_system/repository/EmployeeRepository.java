package myjava.university_management_system.repository;

import java.util.List;
import java.util.Optional;
import myjava.university_management_system.model.people.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    boolean existsByEmployeeCodeIgnoreCase(String employeeCode);

    Optional<Employee> findByEmployeeCodeIgnoreCase(String employeeCode);
    @Query("SELECT e.employeeCode FROM Employee e")
    List<String> findAllEmployeeCodes();

    @Query("""
        SELECT e FROM Employee e
        JOIN FETCH e.department d
        WHERE NOT EXISTS (
            SELECT 1 FROM Teacher t WHERE t.employee = e
        )
        ORDER BY e.fullName ASC
        """)
    List<Employee> findUnlinkedEmployees();
}
