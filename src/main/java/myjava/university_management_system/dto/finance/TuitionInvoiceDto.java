package myjava.university_management_system.dto.finance;

import java.math.BigDecimal;
import java.time.LocalDate;

public class TuitionInvoiceDto {

    private Long invoiceId;
    private String invoiceNumber;
    private Long studentId;
    private Long semesterId;
    private Long feeStructureId;
    private String invoiceType;
    private String description;
    private BigDecimal baseFeeSnapshot;
    private BigDecimal extraFeeSnapshot;
    private BigDecimal discountAmount;
    private String discountReason;
    private BigDecimal netDue;
    private String currencyCode;
    private LocalDate dueDate;
    private String status;

    public Long getInvoiceId() { return invoiceId; }
    public void setInvoiceId(Long invoiceId) { this.invoiceId = invoiceId; }
    public String getInvoiceNumber() { return invoiceNumber; }
    public void setInvoiceNumber(String invoiceNumber) { this.invoiceNumber = invoiceNumber; }
    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }
    public Long getSemesterId() { return semesterId; }
    public void setSemesterId(Long semesterId) { this.semesterId = semesterId; }
    public Long getFeeStructureId() { return feeStructureId; }
    public void setFeeStructureId(Long feeStructureId) { this.feeStructureId = feeStructureId; }
    public String getInvoiceType() { return invoiceType; }
    public void setInvoiceType(String invoiceType) { this.invoiceType = invoiceType; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public BigDecimal getBaseFeeSnapshot() { return baseFeeSnapshot; }
    public void setBaseFeeSnapshot(BigDecimal baseFeeSnapshot) { this.baseFeeSnapshot = baseFeeSnapshot; }
    public BigDecimal getExtraFeeSnapshot() { return extraFeeSnapshot; }
    public void setExtraFeeSnapshot(BigDecimal extraFeeSnapshot) { this.extraFeeSnapshot = extraFeeSnapshot; }
    public BigDecimal getDiscountAmount() { return discountAmount; }
    public void setDiscountAmount(BigDecimal discountAmount) { this.discountAmount = discountAmount; }
    public String getDiscountReason() { return discountReason; }
    public void setDiscountReason(String discountReason) { this.discountReason = discountReason; }
    public BigDecimal getNetDue() { return netDue; }
    public void setNetDue(BigDecimal netDue) { this.netDue = netDue; }
    public String getCurrencyCode() { return currencyCode; }
    public void setCurrencyCode(String currencyCode) { this.currencyCode = currencyCode; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}