package myjava.university_management_system.model.academic;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.Nationalized;

import java.math.BigDecimal;

@Entity
@Table(name = "assessment_types")
public class AssessmentType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "assessment_type_id")
    private Long assessmentTypeId;

    @Column(name = "type_code", nullable = false, unique = true, length = 30)
    private String typeCode;

    @Nationalized
    @Column(name = "type_name", nullable = false, length = 80)
    private String typeName;

    @Column(name = "default_weight", nullable = false, precision = 5, scale = 2)
    private BigDecimal defaultWeight = BigDecimal.ZERO;

    @Column(name = "is_attendance_synced", nullable = false)
    private boolean attendanceSynced;

    @Column(name = "sort_order", nullable = false)
    private Integer sortOrder = 0;

    @Column(name = "is_active", nullable = false)
    private boolean active = true;

    public AssessmentType() {
    }

    public AssessmentType(String typeCode,
                          String typeName,
                          BigDecimal defaultWeight,
                          boolean attendanceSynced,
                          Integer sortOrder) {
        this.typeCode = typeCode;
        this.typeName = typeName;
        this.defaultWeight = defaultWeight;
        this.attendanceSynced = attendanceSynced;
        this.sortOrder = sortOrder;
        this.active = true;
    }

    public Long getAssessmentTypeId() {
        return assessmentTypeId;
    }

    public String getTypeCode() {
        return typeCode;
    }

    public void setTypeCode(String typeCode) {
        this.typeCode = typeCode;
    }

    public String getTypeName() {
        return typeName;
    }

    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }

    public BigDecimal getDefaultWeight() {
        return defaultWeight;
    }

    public void setDefaultWeight(BigDecimal defaultWeight) {
        this.defaultWeight = defaultWeight;
    }

    public boolean isAttendanceSynced() {
        return attendanceSynced;
    }

    public void setAttendanceSynced(boolean attendanceSynced) {
        this.attendanceSynced = attendanceSynced;
    }

    public Integer getSortOrder() {
        return sortOrder;
    }

    public void setSortOrder(Integer sortOrder) {
        this.sortOrder = sortOrder;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}