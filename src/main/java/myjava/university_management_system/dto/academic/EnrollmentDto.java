package myjava.university_management_system.dto.academic;

import java.time.LocalDate;

public class EnrollmentDto {

    private Long enrollmentId;
    private Long studentId;
    private Long classSectionId;
    private Long semesterId;
    private LocalDate enrolledDate;
    private String status;

    public Long getEnrollmentId() { return enrollmentId; }
    public void setEnrollmentId(Long enrollmentId) { this.enrollmentId = enrollmentId; }
    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }
    public Long getClassSectionId() { return classSectionId; }
    public void setClassSectionId(Long classSectionId) { this.classSectionId = classSectionId; }
    public Long getSemesterId() { return semesterId; }
    public void setSemesterId(Long semesterId) { this.semesterId = semesterId; }
    public LocalDate getEnrolledDate() { return enrolledDate; }
    public void setEnrolledDate(LocalDate enrolledDate) { this.enrolledDate = enrolledDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}