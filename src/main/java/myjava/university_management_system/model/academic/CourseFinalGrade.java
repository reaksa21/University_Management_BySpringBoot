package myjava.university_management_system.model.academic;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "course_final_grades")
public class CourseFinalGrade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "final_grade_id")
    private Long finalGradeId;

    @Column(name = "enrollment_id", nullable = false)
    private Long enrollmentId;

    @Column(name = "course_assignment_id", nullable = false)
    private Long courseAssignmentId;

    @Column(name = "total_score")
    private BigDecimal totalScore;

    @Column(name = "letter_grade", length = 5)
    private String letterGrade;

    @Column(name = "grade_point")
    private BigDecimal gradePoint;

    @Column(name = "result_status", length = 15)
    private String resultStatus;

    @Column(name = "counts_in_gpa", nullable = false)
    private Boolean countsInGpa = Boolean.TRUE;

    @Column(name = "is_published", nullable = false)
    private Boolean isPublished = Boolean.FALSE;

    @Column(name = "calculated_at", nullable = false)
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