package myjava.university_management_system.model.academic;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;

@Entity
@Table(name = "assessment_configs")
public class AssessmentConfig {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "assessment_config_id")
    private Long assessmentConfigId;

    @Column(name = "course_assignment_id", nullable = false)
    private Long courseAssignmentId;

    @Column(name = "assessment_type_id", nullable = false)
    private Long assessmentTypeId;

    @Column(name = "weight_percent", nullable = false)
    private BigDecimal weightPercent;

    @Column(name = "max_raw_score", nullable = false)
    private BigDecimal maxRawScore;

    public Long getAssessmentConfigId() { return assessmentConfigId; }
    public void setAssessmentConfigId(Long assessmentConfigId) { this.assessmentConfigId = assessmentConfigId; }
    public Long getCourseAssignmentId() { return courseAssignmentId; }
    public void setCourseAssignmentId(Long courseAssignmentId) { this.courseAssignmentId = courseAssignmentId; }
    public Long getAssessmentTypeId() { return assessmentTypeId; }
    public void setAssessmentTypeId(Long assessmentTypeId) { this.assessmentTypeId = assessmentTypeId; }
    public BigDecimal getWeightPercent() { return weightPercent; }
    public void setWeightPercent(BigDecimal weightPercent) { this.weightPercent = weightPercent; }
    public BigDecimal getMaxRawScore() { return maxRawScore; }
    public void setMaxRawScore(BigDecimal maxRawScore) { this.maxRawScore = maxRawScore; }
}