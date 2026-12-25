package myjava.university_management_system.service;

import java.util.List;
import myjava.university_management_system.dto.teacher.TeacherFormDto;
import myjava.university_management_system.dto.teacher.TeacherListDto;
import myjava.university_management_system.model.academic.Department;
import myjava.university_management_system.model.people.Employee;
import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;

public interface TeacherService {
    Page<TeacherListDto> search(String q, int page, int size);
    TeacherFormDto getFormById(Long teacherId);
    List<Department> findAllDepartments();
    List<Employee> findUnlinkedEmployees();
    String previewNextTeacherCode();
    String previewNextEmployeeCode();
    Long create(TeacherFormDto form, MultipartFile photo);
    void update(Long teacherId, TeacherFormDto form, MultipartFile photo);
    void toggleStatus(Long teacherId);
}
