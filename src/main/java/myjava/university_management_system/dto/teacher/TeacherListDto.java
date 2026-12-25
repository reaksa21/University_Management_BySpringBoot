package myjava.university_management_system.dto.teacher;

import myjava.university_management_system.enums.ContractType;
import myjava.university_management_system.enums.EmployeeStatus;
import myjava.university_management_system.model.people.Employee;
import myjava.university_management_system.model.people.Teacher;

public record TeacherListDto(
    Long teacherId,
    String teacherCode,
    String employeeCode,
    String fullName,
    String fullNameKh,
    String departmentCode,
    String departmentName,
    String academicRank,
    String qualification,
    String specialization,
    ContractType contractType,
    String phone,
    EmployeeStatus status,
    String photoPath
) {
    public static TeacherListDto fromEntity(Teacher t) {
        Employee e = t.getEmployee();
        return new TeacherListDto(
            t.getTeacherId(),
            t.getTeacherCode(),
            e.getEmployeeCode(),
            e.getFullName(),
            e.getFullNameKh(),
            e.getDepartment().getDepartmentCode(),
            e.getDepartment().getDepartmentName(),
            t.getAcademicRank(),
            t.getQualification(),
            t.getSpecialization(),
            e.getContractType(),
            e.getPhone(),
            t.getStatus(),
            e.getPhotoPath()
        );
    }
}
