package myjava.university_management_system.dto.academic;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class CourseFinalGradeDto {

    private Long finalGradeId;
    private Long enrollmentId;
    private Long courseAssignmentId;
    private BigDecimal totalScore;
    private String letterGrade;
    private BigDecimal gradePoint;
    private String resultStatus;
    private Boolean countsInGpa;
    private Boolean isPublished;
    private LocalDateTime calculatedAt;

    public Long getFinalGradeId() { return finalGradeId; }
    public void setFinalGradeId(Long finalGradeId) { this.finalGradeId = finalGradeId; }
    public Long getEnrollmentId() { return enrollmentId; }
    public void setEnrollmentId(Long enrollmentId) { this.enrollmentId = enrollmentId; }
    public Long getCourseAssignmentId() { return courseAssignmentId; }
    public void setCourseAssignmentId(Long courseAssignmentId) { this.courseAssignmentId = courseAssignmentId; }
    public BigDecimal getTotalScore() { return totalScore; }
    public void setTotalScore(BigDecimal totalScore) { this.totalScore = totalScore; }
    public String getLetterGrade() { return letterGrade; }
    public void setLetterGrade(String letterGrade) { this.letterGrade = letterGrade; }
    public BigDecimal getGradePoint() { return gradePoint; }
    public void setGradePoint(BigDecimal gradePoint) { this.gradePoint = gradePoint; }
    public String getResultStatus() { return resultStatus; }
    public void setResultStatus(String resultStatus) { this.resultStatus = resultStatus; }
    public Boolean getCountsInGpa() { return countsInGpa; }
    public void setCountsInGpa(Boolean countsInGpa) { this.countsInGpa = countsInGpa; }
    public Boolean getIsPublished() { return isPublished; }
    public void setIsPublished(Boolean isPublished) { this.isPublished = isPublished; }
    public LocalDateTime getCalculatedAt() { return calculatedAt; }
    public void setCalculatedAt(LocalDateTime calculatedAt) { this.calculatedAt = calculatedAt; }
}