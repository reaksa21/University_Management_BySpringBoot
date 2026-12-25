package myjava.university_management_system.model.academic;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import myjava.university_management_system.enums.DepartmentType;
import myjava.university_management_system.model.base.BaseEntity;

@Entity
@Table(name = "departments", schema = "dbo")
public class Department extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "department_id")
    private Long departmentId;

    @Column(name = "department_code", nullable = false, unique = true, length = 30)
    private String departmentCode;

    @Column(name = "department_name", nullable = false, length = 150)
    private String departmentName;

    @Enumerated(EnumType.STRING)
    @Column(name = "department_type", nullable = false, length = 20)
    private DepartmentType departmentType = DepartmentType.ACADEMIC;

    @Column(name = "description", length = 300)
    private String description;

    @Column(name = "is_active", nullable = false)
    private boolean active = true;

    protected Department() {
    }

    public Department(String departmentCode, String departmentName, DepartmentType departmentType) {
        if (departmentCode == null || departmentCode.isBlank()) {
            throw new IllegalArgumentException("Department code is required.");
        }
        this.departmentCode = departmentCode.trim().toUpperCase();
        updateDetails(departmentName, departmentType, null);
    }

    public void updateDetails(String departmentName, DepartmentType departmentType, String description) {
        if (departmentName == null || departmentName.isBlank()) {
            throw new IllegalArgumentException("Department name is required.");
        }
        if (departmentType == null) {
            throw new IllegalArgumentException("Department type is required.");
        }
        this.departmentName = departmentName.trim();
        this.departmentType = departmentType;
        this.description = (description == null || description.isBlank()) ? null : description.trim();
    }

    public void changeActiveStatus(boolean active) {
        this.active = active;
    }

    public Long getDepartmentId() { return departmentId; }
    public String getDepartmentCode() { return departmentCode; }
    public String getDepartmentName() { return departmentName; }
    public void setDepartmentName(String departmentName) { this.departmentName = departmentName; }
    public DepartmentType getDepartmentType() { return departmentType; }
    public void setDepartmentType(DepartmentType departmentType) { this.departmentType = departmentType; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
