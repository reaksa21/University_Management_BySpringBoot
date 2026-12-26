package myjava.university_management_system.dto.payroll;

import java.math.BigDecimal;

public class PayrollRunDto {

    private Long payrollRunId;
    private Short payYear;
    private Byte payMonth;
    private String periodCode;
    private BigDecimal standardWorkingDays;
    private BigDecimal hoursPerDay;
    private BigDecimal otRateMultiplier;
    private String currencyCode;
    private Integer totalEmployees;
    private BigDecimal totalNetSalary;
    private String status;
    private String notes;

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
}