package myjava.university_management_system.dto.finance;

import java.math.BigDecimal;
import java.time.LocalDate;

public class FeeStructureDto {

    private Long feeStructureId;
    private String feeCode;
    private Long programId;
    private Long semesterId;
    private Byte yearLevel;
    private String feeName;
    private BigDecimal tuitionAmount;
    private BigDecimal registrationFee;
    private BigDecimal labOtherFee;
    private String currencyCode;
    private LocalDate defaultDueDate;
    private Boolean isActive;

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