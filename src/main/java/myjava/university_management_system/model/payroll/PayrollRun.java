package myjava.university_management_system.model.payroll;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import myjava.university_management_system.model.base.BaseEntity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "payroll_runs")
public class PayrollRun extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "payroll_run_id")
    private Long payrollRunId;

    @Column(name = "pay_year", nullable = false)
    private Short payYear;

    @Column(name = "pay_month", nullable = false)
    private Byte payMonth;

    @Column(name = "period_code", nullable = false, length = 7)
    private String periodCode;

    @Column(name = "standard_working_days", nullable = false)
    private BigDecimal standardWorkingDays = BigDecimal.valueOf(26);

    @Column(name = "hours_per_day", nullable = false)
    private BigDecimal hoursPerDay = BigDecimal.valueOf(8);

    @Column(name = "ot_rate_multiplier", nullable = false)
    private BigDecimal otRateMultiplier = BigDecimal.valueOf(1.5);

    @Column(name = "currency_code", nullable = false, length = 3)
    private String currencyCode = "USD";

    @Column(name = "total_employees", nullable = false)
    private Integer totalEmployees = 0;

    @Column(name = "total_net_salary", nullable = false)
    private BigDecimal totalNetSalary = BigDecimal.ZERO;

    @Column(name = "status", nullable = false, length = 15)
    private String status = "DRAFT";

    @Column(name = "notes", length = 300)
    private String notes;

    @Column(name = "generated_by", nullable = false)
    private Long generatedBy;

    @Column(name = "approved_by")
    private Long approvedBy;

    @Column(name = "approved_at")
    private LocalDateTime approvedAt;

    @Column(name = "paid_by")
    private Long paidBy;

    @Column(name = "paid_at")
    private LocalDateTime paidAt;

    public Long getPayrollRunId() { return payrollRunId; }
    public void setPayrollRunId(Long payrollRunId) { this.payrollRunId = payrollRunId; }
    public Short getPayYear() { return payYear; }
    public void setPayYear(Short payYear) { this.payYear = payYear; }
    public Byte getPayMonth() { return payMonth; }
    public void setPayMonth(Byte payMonth) { this.payMonth = payMonth; }
    public String getPeriodCode() { return periodCode; }
    public void setPeriodCode(String periodCode) { this.periodCode = periodCode; }
    public BigDecimal getStandardWorkingDays() { return standardWorkingDays; }
    public void setStandardWorkingDays(BigDecimal standardWorkingDays) { this.standardWorkingDays = standardWorkingDays; }
    public BigDecimal getHoursPerDay() { return hoursPerDay; }
    public void setHoursPerDay(BigDecimal hoursPerDay) { this.hoursPerDay = hoursPerDay; }
    public BigDecimal getOtRateMultiplier() { return otRateMultiplier; }
    public void setOtRateMultiplier(BigDecimal otRateMultiplier) { this.otRateMultiplier = otRateMultiplier; }
    public String getCurrencyCode() { return currencyCode; }
    public void setCurrencyCode(String currencyCode) { this.currencyCode = currencyCode; }
    public Integer getTotalEmployees() { return totalEmployees; }
    public void setTotalEmployees(Integer totalEmployees) { this.totalEmployees = totalEmployees; }
    public BigDecimal getTotalNetSalary() { return totalNetSalary; }
    public void setTotalNetSalary(BigDecimal totalNetSalary) { this.totalNetSalary = totalNetSalary; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
    public Long getGeneratedBy() { return generatedBy; }
    public void setGeneratedBy(Long generatedBy) { this.generatedBy = generatedBy; }
    public Long getApprovedBy() { return approvedBy; }
    public void setApprovedBy(Long approvedBy) { this.approvedBy = approvedBy; }
    public LocalDateTime getApprovedAt() { return approvedAt; }
    public void setApprovedAt(LocalDateTime approvedAt) { this.approvedAt = approvedAt; }
    public Long getPaidBy() { return paidBy; }
    public void setPaidBy(Long paidBy) { this.paidBy = paidBy; }
    public LocalDateTime getPaidAt() { return paidAt; }
    public void setPaidAt(LocalDateTime paidAt) { this.paidAt = paidAt; }
}