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
import java.time.LocalDate;
import myjava.university_management_system.enums.Gender;
import myjava.university_management_system.enums.StudentStatus;
import myjava.university_management_system.model.academic.Program;
import myjava.university_management_system.model.base.PersonEntity;

@Entity
@Table(name = "students", schema = "dbo")
public class Student extends PersonEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "student_id")
    private Long studentId;

    @Column(name = "student_code", nullable = false, unique = true, length = 30)
    private String studentCode;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "program_id", nullable = false)
    private Program program;

    @Column(name = "current_year_level", nullable = false)
    private Byte currentYearLevel = 1;

    @Column(name = "batch_name", length = 40)
    private String batchName;

    @Column(name = "full_name_kh", length = 150)
    private String fullNameKh;

    @Column(name = "date_of_birth", nullable = false)
    private LocalDate dateOfBirth;

    @Column(name = "photo_path", length = 300)
    private String photoPath;

    @Column(name = "enrollment_date", nullable = false)
    private LocalDate enrollmentDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private StudentStatus status = StudentStatus.ACTIVE;

    protected Student() {
    }

    public Student(String studentCode, Program program, String fullName, Gender gender,
                   LocalDate dateOfBirth, LocalDate enrollmentDate) {
        super(fullName, gender, null, null, null);
        if (studentCode == null || studentCode.isBlank()) {
            throw new IllegalArgumentException("Student code is required.");
        }
        if (program == null) {
            throw new IllegalArgumentException("Program is required.");
        }
        if (dateOfBirth == null) {
            throw new IllegalArgumentException("Date of birth is required.");
        }
        if (enrollmentDate == null) {
            throw new IllegalArgumentException("Enrollment date is required.");
        }
        this.studentCode = studentCode.trim().toUpperCase();
        this.program = program;
        this.dateOfBirth = dateOfBirth;
        this.enrollmentDate = enrollmentDate;
    }

    // Domain rule encapsulated in the model
    public void promoteToNextYear() {
        if (this.status != StudentStatus.ACTIVE) {
            throw new IllegalStateException("Only ACTIVE students can be promoted (current status: " + this.status + ").");
        }
        byte maxYears = program.getDurationYears();
        if (this.currentYearLevel >= maxYears) {
            throw new IllegalStateException("Student is already in the final year (" + maxYears + ").");
        }
        this.currentYearLevel = (byte) (this.currentYearLevel + 1);
    }

    @Override
    public String getPersonCode() {
        return studentCode;
    }

    @Override
    public String getRoleLabel() {
        return "Student";
    }

    public Long getStudentId() { return studentId; }
    public String getStudentCode() { return studentCode; }
    public Program getProgram() { return program; }
    public void setProgram(Program program) { this.program = program; }
    public Byte getCurrentYearLevel() { return currentYearLevel; }
    public void setCurrentYearLevel(Byte currentYearLevel) { this.currentYearLevel = currentYearLevel; }
    public String getBatchName() { return batchName; }
    public void setBatchName(String batchName) { this.batchName = batchName; }
    public String getFullNameKh() { return fullNameKh; }
    public void setFullNameKh(String fullNameKh) { this.fullNameKh = fullNameKh; }
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    public String getPhotoPath() { return photoPath; }
    public void setPhotoPath(String photoPath) { this.photoPath = photoPath; }
    public LocalDate getEnrollmentDate() { return enrollmentDate; }
    public void setEnrollmentDate(LocalDate enrollmentDate) {
        if (enrollmentDate == null) {
            throw new IllegalArgumentException("Enrollment date is required.");
        }
        this.enrollmentDate = enrollmentDate;
    }
    public StudentStatus getStatus() { return status; }
    public void setStatus(StudentStatus status) { this.status = status; }
}
