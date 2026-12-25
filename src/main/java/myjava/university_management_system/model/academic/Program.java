package myjava.university_management_system.model.academic;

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
import myjava.university_management_system.enums.DegreeLevel;
import myjava.university_management_system.model.base.BaseEntity;

@Entity
@Table(name = "programs", schema = "dbo")
public class Program extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "program_id")
    private Long programId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "department_id", nullable = false)
    private Department department;

    @Column(name = "program_code", nullable = false, unique = true, length = 30)
    private String programCode;

    @Column(name = "program_name", nullable = false, length = 150)
    private String programName;

    @Enumerated(EnumType.STRING)
    @Column(name = "degree_level", nullable = false, length = 20)
    private DegreeLevel degreeLevel = DegreeLevel.BACHELOR;

    @Column(name = "duration_years", nullable = false)
    private Byte durationYears = 4;

    @Column(name = "description", length = 300)
    private String description;

    @Column(name = "is_active", nullable = false)
    private boolean active = true;

    protected Program() {
    }

    public Program(Department department, String programCode, String programName,
                   DegreeLevel degreeLevel, byte durationYears) {
        if (programCode == null || programCode.isBlank()) {
            throw new IllegalArgumentException("Program code is required.");
        }
        this.programCode = programCode.trim().toUpperCase();
        updateDetails(department, programName, degreeLevel, durationYears, null);
    }

    public void updateDetails(Department department, String programName, DegreeLevel degreeLevel,
                              byte durationYears, String description) {
        if (department == null) {
            throw new IllegalArgumentException("Department is required.");
        }
        if (programName == null || programName.isBlank()) {
            throw new IllegalArgumentException("Program name is required.");
        }
        if (degreeLevel == null) {
            throw new IllegalArgumentException("Degree level is required.");
        }
        if (durationYears < 1 || durationYears > 8) {
            throw new IllegalArgumentException("Duration years must be between 1 and 8.");
        }
        this.department = department;
        this.programName = programName.trim();
        this.degreeLevel = degreeLevel;
        this.durationYears = durationYears;
        this.description = (description == null || description.isBlank()) ? null : description.trim();
    }

    public void changeActiveStatus(boolean active) {
        this.active = active;
    }

    public Long getProgramId() { return programId; }
    public Department getDepartment() { return department; }
    public String getProgramCode() { return programCode; }
    public String getProgramName() { return programName; }
    public DegreeLevel getDegreeLevel() { return degreeLevel; }
    public Byte getDurationYears() { return durationYears; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
