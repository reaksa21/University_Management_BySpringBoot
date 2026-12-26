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
@Table(name = "payroll_items")
public class PayrollItem extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "payroll_item_id")
    private Long payrollItemId;

    @Column(name = "payroll_run_id", nullable = false)
    private Long payrollRunId;

    @Column(name = "employee_id", nullable = false)
    private Long employeeId;

    @Column(name = "department_name_snapshot", length = 150)
    private String departmentNameSnapshot;

    @Column(name = "job_title_snapshot", length = 120)
    private String jobTitleSnapshot;

    @Column(name = "bank_name_snapshot", length = 100)
    private String bankNameSnapshot;

    @Column(name = "bank_account_snapshot", length = 60)
    private String bankAccountSnapshot;

    @Column(name = "base_salary_snapshot", nullable = false)
    private BigDecimal baseSalarySnapshot = BigDecimal.ZERO;

    @Column(name = "present_days", nullable = false)
    private BigDecimal presentDays = BigDecimal.ZERO;

    @Column(name = "paid_leave_days", nullable = false)
    private BigDecimal paidLeaveDays = BigDecimal.ZERO;

    @Column(name = "unpaid_absent_days", nullable = false)
    private BigDecimal unpaidAbsentDays = BigDecimal.ZERO;

    @Column(name = "ot_hours", nullable = false)
    private BigDecimal otHours = BigDecimal.ZERO;

    @Column(name = "ot_pay", nullable = false)
    private BigDecimal otPay = BigDecimal.ZERO;

    @Column(name = "allowance_bonus", nullable = false)
    private BigDecimal allowanceBonus = BigDecimal.ZERO;

    @Column(name = "absence_deduction", nullable = false)
    private BigDecimal absenceDeduction = BigDecimal.ZERO;

    @Column(name = "tax_other_deduction", nullable = false)
    private BigDecimal taxOtherDeduction = BigDecimal.ZERO;

    @Column(name = "net_salary", nullable = false)
    private BigDecimal netSalary = BigDecimal.ZERO;

    @Column(name = "currency_code", nullable = false, length = 3)
    private String currencyCode = "USD";

    @Column(name = "status", nullable = false, length = 15)
    private String status = "ACTIVE";

    @Column(name = "adjustment_note", length = 300)
    private String adjustmentNote;

    @Column(name = "paid_at")
    private LocalDateTime paidAt;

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
    public LocalDateTime getPaidAt() { return paidAt; }
    public void setPaidAt(LocalDateTime paidAt) { this.paidAt = paidAt; }
}