package myjava.university_management_system.dto.payroll;

import java.math.BigDecimal;

public class PayrollItemDto {

    private Long payrollItemId;
    private Long payrollRunId;
    private Long employeeId;
    private String departmentNameSnapshot;
    private String jobTitleSnapshot;
    private String bankNameSnapshot;
    private String bankAccountSnapshot;
    private BigDecimal baseSalarySnapshot;
    private BigDecimal presentDays;
    private BigDecimal paidLeaveDays;
    private BigDecimal unpaidAbsentDays;
    private BigDecimal otHours;
    private BigDecimal otPay;
    private BigDecimal allowanceBonus;
    private BigDecimal absenceDeduction;
    private BigDecimal taxOtherDeduction;
    private BigDecimal netSalary;
    private String currencyCode;
    private String status;
    private String adjustmentNote;

    public Long getPayrollItemId() { return payrollItemId; }
    public void setPayrollItemId(Long payrollItemId) { this.payrollItemId = payrollItemId; }
    public Long getPayrollRunId() { return payrollRunId; }
    public void setPayrollRunId(Long payrollRunId) { this.payrollRunId = payrollRunId; }
    public Long getEmployeeId() { return employeeId; }
    public void setEmployeeId(Long employeeId) { this.employeeId = employeeId; }
    public String getDepartmentNameSnapshot() { return departmentNameSnapshot; }
    public void setDepartmentNameSnapshot(String departmentNameSnapshot) { this.departmentNameSnapshot = departmentNameSnapshot; }
    public String getJobTitleSnapshot() { return jobTitleSnapshot; }
    public void setJobTitleSnapshot(String jobTitleSnapshot) { this.jobTitleSnapshot = jobTitleSnapshot; }
    public String getBankNameSnapshot() { return bankNameSnapshot; }
    public void setBankNameSnapshot(String bankNameSnapshot) { this.bankNameSnapshot = bankNameSnapshot; }
    public String getBankAccountSnapshot() { return bankAccountSnapshot; }
    public void setBankAccountSnapshot(String bankAccountSnapshot) { this.bankAccountSnapshot = bankAccountSnapshot; }
    public BigDecimal getBaseSalarySnapshot() { return baseSalarySnapshot; }
    public void setBaseSalarySnapshot(BigDecimal baseSalarySnapshot) { this.baseSalarySnapshot = baseSalarySnapshot; }
    public BigDecimal getPresentDays() { return presentDays; }
    public void setPresentDays(BigDecimal presentDays) { this.presentDays = presentDays; }
    public BigDecimal getPaidLeaveDays() { return paidLeaveDays; }
    public void setPaidLeaveDays(BigDecimal paidLeaveDays) { this.paidLeaveDays = paidLeaveDays; }
    public BigDecimal getUnpaidAbsentDays() { return unpaidAbsentDays; }
    public void setUnpaidAbsentDays(BigDecimal unpaidAbsentDays) { this.unpaidAbsentDays = unpaidAbsentDays; }
    public BigDecimal getOtHours() { return otHours; }
    public void setOtHours(BigDecimal otHours) { this.otHours = otHours; }
    public BigDecimal getOtPay() { return otPay; }
    public void setOtPay(BigDecimal otPay) { this.otPay = otPay; }
    public BigDecimal getAllowanceBonus() { return allowanceBonus; }
    public void setAllowanceBonus(BigDecimal allowanceBonus) { this.allowanceBonus = allowanceBonus; }
    public BigDecimal getAbsenceDeduction() { return absenceDeduction; }
    public void setAbsenceDeduction(BigDecimal absenceDeduction) { this.absenceDeduction = absenceDeduction; }
    public BigDecimal getTaxOtherDeduction() { return taxOtherDeduction; }
    public void setTaxOtherDeduction(BigDecimal taxOtherDeduction) { this.taxOtherDeduction = taxOtherDeduction; }
    public BigDecimal getNetSalary() { return netSalary; }
    public void setNetSalary(BigDecimal netSalary) { this.netSalary = netSalary; }
    public String getCurrencyCode() { return currencyCode; }
    public void setCurrencyCode(String currencyCode) { this.currencyCode = currencyCode; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getAdjustmentNote() { return adjustmentNote; }
    public void setAdjustmentNote(String adjustmentNote) { this.adjustmentNote = adjustmentNote; }
}