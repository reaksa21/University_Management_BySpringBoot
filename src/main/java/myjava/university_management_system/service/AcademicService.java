package myjava.university_management_system.service;

import java.util.List;
import myjava.university_management_system.dto.AcademicDtos.DepartmentRequest;
import myjava.university_management_system.dto.AcademicDtos.ProgramRequest;
import myjava.university_management_system.dto.AcademicDtos.ProgramRow;
import myjava.university_management_system.model.academic.Department;

public interface AcademicService {
    List<Department> findAllDepartments();
    List<Department> findActiveDepartments();
    List<ProgramRow> findAllPrograms();
    List<ProgramRow> findActivePrograms();
    void createDepartment(DepartmentRequest req);
    void toggleDepartment(Long id);
    void deleteDepartment(Long id);
    void createProgram(ProgramRequest req);
    void toggleProgram(Long id);
    void deleteProgram(Long id);
}
