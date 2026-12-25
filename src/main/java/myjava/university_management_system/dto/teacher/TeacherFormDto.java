package myjava.university_management_system.dto.teacher;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import myjava.university_management_system.enums.ContractType;
import myjava.university_management_system.enums.CurrencyCode;
import myjava.university_management_system.enums.EmployeeStatus;
import myjava.university_management_system.enums.Gender;
import myjava.university_management_system.model.people.Employee;
import myjava.university_management_system.model.people.Teacher;
import org.springframework.format.annotation.DateTimeFormat;

public class TeacherFormDto {

    private Long teacherId;

    // "NEW" creates a new FACULTY Employee together with Teacher; "EXISTING" links an existing Employee
    private String mode = "NEW";
    private Long existingEmployeeId;

    @Size(max = 30, message = "Teacher code must be 30 characters or fewer.")
    private String teacherCode;

    @Size(max = 150, message = "Qualification must be 150 characters or fewer.")
    private String qualification;

    @Size(max = 200, message = "Specialization must be 200 characters or fewer.")
    private String specialization;

    @Size(max = 80, message = "Academic rank must be 80 characters or fewer.")
    private String academicRank;

    private EmployeeStatus status = EmployeeStatus.ACTIVE;

    // Employee profile fields (used on NEW create and on edit)
    @Size(max = 30, message = "Employee code must be 30 characters or fewer.")
    private String employeeCode;

    private Long departmentId;

    @Size(max = 150, message = "Full name must be 150 characters or fewer.")
    private String fullName;

    @Size(max = 150, message = "Khmer name must be 150 characters or fewer.")
    private String fullNameKh;

    private Gender gender;

    @Size(max = 30, message = "Phone must be 30 characters or fewer.")
    private String phone;

    @Email(message = "Enter a valid email address.")
    @Size(max = 150, message = "Email must be 150 characters or fewer.")
    private String email;

    @Size(max = 350, message = "Address must be 350 characters or fewer.")
    private String address;

    @Size(max = 120, message = "Job title must be 120 characters or fewer.")
    private String jobTitle = "Lecturer";

    private ContractType contractType = ContractType.FULL_TIME;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate hireDate = LocalDate.now();

    @DecimalMin(value = "0.00", message = "Base salary cannot be negative.")
    private BigDecimal baseSalary = BigDecimal.ZERO;

    private CurrencyCode salaryCurrency = CurrencyCode.USD;

    private String photoPath;

    public static TeacherFormDto fromEntity(Teacher t) {
        Employee e = t.getEmployee();
        TeacherFormDto dto = new TeacherFormDto();
        dto.setTeacherId(t.getTeacherId());
        dto.setMode("EDIT");
        dto.setTeacherCode(t.getTeacherCode());
        dto.setQualification(t.getQualification());
        dto.setSpecialization(t.getSpecialization());
        dto.setAcademicRank(t.getAcademicRank());
        dto.setStatus(t.getStatus());

        dto.setEmployeeCode(e.getEmployeeCode());
        dto.setDepartmentId(e.getDepartment().getDepartmentId());
        dto.setFullName(e.getFullName());
        dto.setFullNameKh(e.getFullNameKh());
        dto.setGender(e.getGender());
        dto.setPhone(e.getPhone());
        dto.setEmail(e.getEmail());
        dto.setAddress(e.getAddress());
        dto.setJobTitle(e.getJobTitle());
        dto.setContractType(e.getContractType());
        dto.setHireDate(e.getHireDate());
        dto.setBaseSalary(e.getBaseSalary());
        dto.setSalaryCurrency(e.getSalaryCurrency());
        dto.setPhotoPath(e.getPhotoPath());
        return dto;
    }

    public Long getTeacherId() { return teacherId; }
    public void setTeacherId(Long teacherId) { this.teacherId = teacherId; }
    public String getMode() { return mode; }
    public void setMode(String mode) { this.mode = mode; }
    public Long getExistingEmployeeId() { return existingEmployeeId; }
    public void setExistingEmployeeId(Long existingEmployeeId) { this.existingEmployeeId = existingEmployeeId; }
    public String getTeacherCode() { return teacherCode; }
    public void setTeacherCode(String teacherCode) { this.teacherCode = teacherCode; }
    public String getQualification() { return qualification; }
    public void setQualification(String qualification) { this.qualification = qualification; }
    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }
    public String getAcademicRank() { return academicRank; }
    public void setAcademicRank(String academicRank) { this.academicRank = academicRank; }
    public EmployeeStatus getStatus() { return status; }
    public void setStatus(EmployeeStatus status) { this.status = status; }
    public String getEmployeeCode() { return employeeCode; }
    public void setEmployeeCode(String employeeCode) { this.employeeCode = employeeCode; }
    public Long getDepartmentId() { return departmentId; }
    public void setDepartmentId(Long departmentId) { this.departmentId = departmentId; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getFullNameKh() { return fullNameKh; }
    public void setFullNameKh(String fullNameKh) { this.fullNameKh = fullNameKh; }
    public Gender getGender() { return gender; }
    public void setGender(Gender gender) { this.gender = gender; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getJobTitle() { return jobTitle; }
    public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }
    public ContractType getContractType() { return contractType; }
    public void setContractType(ContractType contractType) { this.contractType = contractType; }
    public LocalDate getHireDate() { return hireDate; }
    public void setHireDate(LocalDate hireDate) { this.hireDate = hireDate; }
    public BigDecimal getBaseSalary() { return baseSalary; }
    public void setBaseSalary(BigDecimal baseSalary) { this.baseSalary = baseSalary; }
    public CurrencyCode getSalaryCurrency() { return salaryCurrency; }
    public void setSalaryCurrency(CurrencyCode salaryCurrency) { this.salaryCurrency = salaryCurrency; }
    public String getPhotoPath() { return photoPath; }
    public void setPhotoPath(String photoPath) { this.photoPath = photoPath; }
}
