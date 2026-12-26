package myjava.university_management_system.dto.academic;

import java.math.BigDecimal;

public class AssessmentConfigDto {

    private Long assessmentConfigId;
    private Long courseAssignmentId;
    private Long assessmentTypeId;
    private BigDecimal weightPercent;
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