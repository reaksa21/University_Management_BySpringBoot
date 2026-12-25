package myjava.university_management_system.service;

import myjava.university_management_system.dto.StudentDtos.StudentForm;
import myjava.university_management_system.dto.StudentDtos.StudentRow;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

public interface StudentService extends CrudService<Long, StudentForm, StudentRow> {
    Page<StudentRow> search(String query, Pageable pageable);
    StudentForm loadForm(Long id);
    void promote(Long id);
    String previewNextCode();
    StudentRow create(StudentForm req, MultipartFile photo);
    StudentRow update(Long id, StudentForm req, MultipartFile photo);
}
