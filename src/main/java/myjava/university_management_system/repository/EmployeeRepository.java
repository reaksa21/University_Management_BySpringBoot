package myjava.university_management_system.repository;

import myjava.university_management_system.model.people.Employee;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    @EntityGraph(attributePaths = "department")
    @Query("SELECT e FROM Employee e")
    List<Employee> findAllWithDepartment();

    @EntityGraph(attributePaths = "department")
    @Query("SELECT e FROM Employee e WHERE e.employeeId = :employeeId")
    Optional<Employee> findByIdWithDepartment(@Param("employeeId") Long employeeId);

    @Query("SELECT e FROM Employee e WHERE e.employeeId NOT IN (SELECT t.employee.employeeId FROM Teacher t WHERE t.employee IS NOT NULL)")
    List<Employee> findUnlinkedEmployees();

    @Query("SELECT e.employeeCode FROM Employee e")
    List<String> findAllEmployeeCodes();

    boolean existsByEmployeeCodeIgnoreCase(String employeeCode);
}