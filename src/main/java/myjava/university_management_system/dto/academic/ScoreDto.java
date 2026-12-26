package myjava.university_management_system.dto.academic;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ScoreDto {

    private Long scoreId;
    private Long enrollmentId;
    private Long assessmentConfigId;
    private BigDecimal rawScore;
    private BigDecimal weightSnapshot;
    private BigDecimal weightedScore;
    private String remark;
    private Long gradedBy;
    private LocalDateTime gradedAt;

    public Long getScoreId() { return scoreId; }
    public void setScoreId(Long scoreId) { this.scoreId = scoreId; }
    public Long getEnrollmentId() { return enrollmentId; }
    public void setEnrollmentId(Long enrollmentId) { this.enrollmentId = enrollmentId; }
    public Long getAssessmentConfigId() { return assessmentConfigId; }
    public void setAssessmentConfigId(Long assessmentConfigId) { this.assessmentConfigId = assessmentConfigId; }
    public BigDecimal getRawScore() { return rawScore; }
    public void setRawScore(BigDecimal rawScore) { this.rawScore = rawScore; }
    public BigDecimal getWeightSnapshot() { return weightSnapshot; }
    public void setWeightSnapshot(BigDecimal weightSnapshot) { this.weightSnapshot = weightSnapshot; }
    public BigDecimal getWeightedScore() { return weightedScore; }
    public void setWeightedScore(BigDecimal weightedScore) { this.weightedScore = weightedScore; }
    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }
    public Long getGradedBy() { return gradedBy; }
    public void setGradedBy(Long gradedBy) { this.gradedBy = gradedBy; }
    public LocalDateTime getGradedAt() { return gradedAt; }
    public void setGradedAt(LocalDateTime gradedAt) { this.gradedAt = gradedAt; }
}