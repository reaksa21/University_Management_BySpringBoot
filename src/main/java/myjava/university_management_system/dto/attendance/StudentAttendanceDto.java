package myjava.university_management_system.dto.attendance;

import java.time.LocalDate;

public class StudentAttendanceDto {

    private Long studentAttendanceId;
    private Long enrollmentId;
    private Long courseAssignmentId;
    private LocalDate sessionDate;
    private String sessionSlot;
    private String status;
    private String remark;
    private Long recordedBy;

    public Long getStudentAttendanceId() { return studentAttendanceId; }
    public void setStudentAttendanceId(Long studentAttendanceId) { this.studentAttendanceId = studentAttendanceId; }
    public Long getEnrollmentId() { return enrollmentId; }
    public void setEnrollmentId(Long enrollmentId) { this.enrollmentId = enrollmentId; }
    public Long getCourseAssignmentId() { return courseAssignmentId; }
    public void setCourseAssignmentId(Long courseAssignmentId) { this.courseAssignmentId = courseAssignmentId; }
    public LocalDate getSessionDate() { return sessionDate; }
    public void setSessionDate(LocalDate sessionDate) { this.sessionDate = sessionDate; }
    public String getSessionSlot() { return sessionSlot; }
    public void setSessionSlot(String sessionSlot) { this.sessionSlot = sessionSlot; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }
    public Long getRecordedBy() { return recordedBy; }
    public void setRecordedBy(Long recordedBy) { this.recordedBy = recordedBy; }
}