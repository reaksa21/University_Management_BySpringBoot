package myjava.university_management_system.model.people;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import myjava.university_management_system.enums.ContractType;
import myjava.university_management_system.enums.CurrencyCode;
import myjava.university_management_system.enums.EmployeeStatus;
import myjava.university_management_system.enums.EmployeeType;
import myjava.university_management_system.enums.Gender;
import myjava.university_management_system.model.academic.Department;
import myjava.university_management_system.model.base.PersonEntity;

@Entity
@Table(name = "employees", schema = "dbo")
public class Employee extends PersonEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "employee_id")
    private Long employeeId;

    @Column(name = "employee_code", nullable = false, unique = true, length = 30)
    private String employeeCode;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "department_id", nullable = false)
    private Department department;

    @Column(name = "full_name_kh", length = 150)
    private String fullNameKh;

    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;

    @Column(name = "photo_path", length = 300)
    private String photoPath;

    @Column(name = "job_title", nullable = false, length = 120)
    private String jobTitle;

    @Enumerated(EnumType.STRING)
    @Column(name = "employee_type", nullable = false, length = 15)
    private EmployeeType employeeType;

    @Enumerated(EnumType.STRING)
    @Column(name = "contract_type", nullable = false, length = 20)
    private ContractType contractType = ContractType.FULL_TIME;

    @Column(name = "hire_date", nullable = false)
    private LocalDate hireDate;

    @Column(name = "base_salary", nullable = false, precision = 15, scale = 2)
    private BigDecimal baseSalary = BigDecimal.ZERO;

    @Enumerated(EnumType.STRING)
    @Column(name = "salary_currency", nullable = false, length = 3)
    private CurrencyCode salaryCurrency = CurrencyCode.USD;

    @Column(name = "bank_name", length = 100)
    private String bankName;

    @Column(name = "bank_account_number", length = 60)
    private String bankAccountNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private EmployeeStatus status = EmployeeStatus.ACTIVE;

    protected Employee() {
    }

    public Employee(String employeeCode, Department department, String fullName, Gender gender,
                    String jobTitle, EmployeeType employeeType, LocalDate hireDate, BigDecimal baseSalary) {
        super(fullName, gender, null, null, null);
        this.employeeCode = employeeCode.trim().toUpperCase();
        this.department = department;
        this.jobTitle = jobTitle.trim();
        this.employeeType = employeeType;
        this.hireDate = hireDate;
        changeBaseSalary(baseSalary);
    }

    public void changeBaseSalary(BigDecimal newSalary) {
        if (newSalary == null || newSalary.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Base salary cannot be negative.");
        }
        this.baseSalary = newSalary;
    }

    @Override
    public String getPersonCode() {
        return employeeCode;
    }

    @Override
    public String getRoleLabel() {
        return employeeType == EmployeeType.FACULTY ? "Faculty" : "Staff";
    }

    public Long getEmployeeId() { return employeeId; }
    public String getEmployeeCode() { return employeeCode; }
    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }
    public String getFullNameKh() { return fullNameKh; }
    public void setFullNameKh(String fullNameKh) { this.fullNameKh = fullNameKh; }
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    public String getPhotoPath() { return photoPath; }
    public void setPhotoPath(String photoPath) { this.photoPath = photoPath; }
    public String getJobTitle() { return jobTitle; }
    public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }
    public EmployeeType getEmployeeType() { return employeeType; }
    public ContractType getContractType() { return contractType; }
    public void setContractType(ContractType contractType) { this.contractType = contractType; }
    public LocalDate getHireDate() { return hireDate; }
    public BigDecimal getBaseSalary() { return baseSalary; }
    public CurrencyCode getSalaryCurrency() { return salaryCurrency; }
    public void setSalaryCurrency(CurrencyCode salaryCurrency) { this.salaryCurrency = salaryCurrency; }
    public String getBankName() { return bankName; }
    public void setBankName(String bankName) { this.bankName = bankName; }
    public String getBankAccountNumber() { return bankAccountNumber; }
    public void setBankAccountNumber(String bankAccountNumber) { this.bankAccountNumber = bankAccountNumber; }
    public EmployeeStatus getStatus() { return status; }
    public void setStatus(EmployeeStatus status) { this.status = status; }
}
