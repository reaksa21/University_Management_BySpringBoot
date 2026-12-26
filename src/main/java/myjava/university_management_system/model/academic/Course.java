package myjava.university_management_system.model.academic;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import myjava.university_management_system.model.base.BaseEntity;

import java.math.BigDecimal;

@Entity
@Table(name = "courses")
public class Course extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "course_id")
    private Long courseId;

    @Column(name = "program_id", nullable = false)
    private Long programId;

    @Column(name = "course_code", nullable = false, length = 30)
    private String courseCode;

    @Column(name = "course_name", nullable = false, length = 120)
    private String courseName;

    @Column(name = "year_level", nullable = false)
    private Byte yearLevel;

    @Column(name = "default_semester_no", nullable = false)
    private Byte defaultSemesterNo;

    @Column(name = "credits", nullable = false, precision = 5, scale = 2)
    private BigDecimal credits;

    @Column(name = "description", length = 500)
    private String description;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = Boolean.TRUE;

    public Long getCourseId() { return courseId; }
    public void setCourseId(Long courseId) { this.courseId = courseId; }
    public Long getProgramId() { return programId; }
    public void setProgramId(Long programId) { this.programId = programId; }
    public String getCourseCode() { return courseCode; }
    public void setCourseCode(String courseCode) { this.courseCode = courseCode; }
    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }
    public Byte getYearLevel() { return yearLevel; }
    public void setYearLevel(Byte yearLevel) { this.yearLevel = yearLevel; }
    public Byte getDefaultSemesterNo() { return defaultSemesterNo; }
    public void setDefaultSemesterNo(Byte defaultSemesterNo) { this.defaultSemesterNo = defaultSemesterNo; }
    public BigDecimal getCredits() { return credits; }
    public void setCredits(BigDecimal credits) { this.credits = credits; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }
}