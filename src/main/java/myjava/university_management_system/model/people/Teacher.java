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
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import myjava.university_management_system.enums.EmployeeStatus;
import myjava.university_management_system.model.base.BaseEntity;
import myjava.university_management_system.model.base.DisplayablePerson;

@Entity
@Table(name = "teachers", schema = "dbo")
public class Teacher extends BaseEntity implements DisplayablePerson {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "teacher_id")
    private Long teacherId;

    @Column(name = "teacher_code", nullable = false, unique = true, length = 30)
    private String teacherCode;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "employee_id", nullable = false, unique = true)
    private Employee employee;

    @Column(name = "qualification", length = 150)
    private String qualification;

    @Column(name = "specialization", length = 200)
    private String specialization;

    @Column(name = "academic_rank", length = 80)
    private String academicRank;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private EmployeeStatus status = EmployeeStatus.ACTIVE;

    protected Teacher() {
    }

    public Teacher(String teacherCode, Employee employee, String qualification, String specialization) {
        this.teacherCode = teacherCode.trim().toUpperCase();
        this.employee = employee;
        this.qualification = qualification;
        this.specialization = specialization;
    }

    @Override
    public String getPersonCode() {
        return teacherCode;
    }

    @Override
    public String getFullName() {
        return employee.getFullName();
    }

    @Override
    public String getRoleLabel() {
        return "Teacher";
    }

    public Long getTeacherId() { return teacherId; }
    public String getTeacherCode() { return teacherCode; }
    public Employee getEmployee() { return employee; }
    public String getQualification() { return qualification; }
    public void setQualification(String qualification) { this.qualification = qualification; }
    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }
    public String getAcademicRank() { return academicRank; }
    public void setAcademicRank(String academicRank) { this.academicRank = academicRank; }
    public EmployeeStatus getStatus() { return status; }
    public void setStatus(EmployeeStatus status) { this.status = status; }
}
