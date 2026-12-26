package myjava.university_management_system.model.academic;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "grading_scales")
public class GradingScale {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "grading_scale_id")
    private Long gradingScaleId;

    @Column(name = "letter_grade", nullable = false, length = 5)
    private String letterGrade;

    @Column(name = "min_score", nullable = false, precision = 5, scale = 2)
    private BigDecimal minScore;

    @Column(name = "max_score", nullable = false, precision = 5, scale = 2)
    private BigDecimal maxScore;

    @Column(name = "grade_point", nullable = false, precision = 3, scale = 2)
    private BigDecimal gradePoint;

    @Column(name = "status_label", nullable = false, length = 15)
    private String statusLabel;

    @Column(name = "description", length = 200)
    private String description;

    public Long getGradingScaleId() { return gradingScaleId; }
    public String getLetterGrade() { return letterGrade; }
    public BigDecimal getMinScore() { return minScore; }
    public BigDecimal getMaxScore() { return maxScore; }
    public BigDecimal getGradePoint() { return gradePoint; }
    public String getStatusLabel() { return statusLabel; }
    public String getDescription() { return description; }
}