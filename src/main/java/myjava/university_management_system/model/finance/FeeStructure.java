package myjava.university_management_system.model.finance;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import myjava.university_management_system.model.base.BaseEntity;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "fee_structures")
public class FeeStructure extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "fee_structure_id")
    private Long feeStructureId;

    @Column(name = "fee_code", nullable = false, length = 40)
    private String feeCode;

    @Column(name = "program_id", nullable = false)
    private Long programId;

    @Column(name = "semester_id", nullable = false)
    private Long semesterId;

    @Column(name = "year_level", nullable = false)
    private Byte yearLevel;

    @Column(name = "fee_name", nullable = false, length = 150)
    private String feeName;

    @Column(name = "tuition_amount", nullable = false)
    private BigDecimal tuitionAmount;

    @Column(name = "registration_fee", nullable = false)
    private BigDecimal registrationFee;

    @Column(name = "lab_other_fee", nullable = false)
    private BigDecimal labOtherFee;

    @Column(name = "currency_code", nullable = false, length = 3)
    private String currencyCode = "USD";

    @Column(name = "default_due_date")
    private LocalDate defaultDueDate;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = Boolean.TRUE;

    public Long getFeeStructureId() { return feeStructureId; }
    public void setFeeStructureId(Long feeStructureId) { this.feeStructureId = feeStructureId; }
    public String getFeeCode() { return feeCode; }
    public void setFeeCode(String feeCode) { this.feeCode = feeCode; }
    public Long getProgramId() { return programId; }
    public void setProgramId(Long programId) { this.programId = programId; }
    public Long getSemesterId() { return semesterId; }
    public void setSemesterId(Long semesterId) { this.semesterId = semesterId; }
    public Byte getYearLevel() { return yearLevel; }
    public void setYearLevel(Byte yearLevel) { this.yearLevel = yearLevel; }
    public String getFeeName() { return feeName; }
    public void setFeeName(String feeName) { this.feeName = feeName; }
    public BigDecimal getTuitionAmount() { return tuitionAmount; }
    public void setTuitionAmount(BigDecimal tuitionAmount) { this.tuitionAmount = tuitionAmount; }
    public BigDecimal getRegistrationFee() { return registrationFee; }
    public void setRegistrationFee(BigDecimal registrationFee) { this.registrationFee = registrationFee; }
    public BigDecimal getLabOtherFee() { return labOtherFee; }
    public void setLabOtherFee(BigDecimal labOtherFee) { this.labOtherFee = labOtherFee; }
    public String getCurrencyCode() { return currencyCode; }
    public void setCurrencyCode(String currencyCode) { this.currencyCode = currencyCode; }
    public LocalDate getDefaultDueDate() { return defaultDueDate; }
    public void setDefaultDueDate(LocalDate defaultDueDate) { this.defaultDueDate = defaultDueDate; }
    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }
}