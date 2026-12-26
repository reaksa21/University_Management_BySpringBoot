package myjava.university_management_system.model.academic;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import myjava.university_management_system.model.base.BaseEntity;

@Entity
@Table(name = "course_assignments")
public class CourseAssignment extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "course_assignment_id")
    private Long courseAssignmentId;

    @Column(name = "course_id", nullable = false)
    private Long courseId;

    @Column(name = "class_section_id", nullable = false)
    private Long classSectionId;

    @Column(name = "semester_id", nullable = false)
    private Long semesterId;

    @Column(name = "teacher_id", nullable = false)
    private Long teacherId;

    @Column(name = "status", nullable = false, length = 20)
    private String status;

    public Long getCourseAssignmentId() { return courseAssignmentId; }
    public void setCourseAssignmentId(Long courseAssignmentId) { this.courseAssignmentId = courseAssignmentId; }
    public Long getCourseId() { return courseId; }
    public void setCourseId(Long courseId) { this.courseId = courseId; }
    public Long getClassSectionId() { return classSectionId; }
    public void setClassSectionId(Long classSectionId) { this.classSectionId = classSectionId; }
    public Long getSemesterId() { return semesterId; }
    public void setSemesterId(Long semesterId) { this.semesterId = semesterId; }
    public Long getTeacherId() { return teacherId; }
    public void setTeacherId(Long teacherId) { this.teacherId = teacherId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}