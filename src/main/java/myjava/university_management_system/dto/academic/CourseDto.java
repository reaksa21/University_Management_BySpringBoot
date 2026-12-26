package myjava.university_management_system.dto.academic;

import java.math.BigDecimal;

public class CourseDto {

    private Long courseId;
    private Long programId;
    private String courseCode;
    private String courseName;
    private Byte yearLevel;
    private Byte defaultSemesterNo;
    private BigDecimal credits;
    private String description;
    private Boolean isActive;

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