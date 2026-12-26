package myjava.university_management_system.model.academic;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import myjava.university_management_system.model.base.BaseEntity;

@Entity
@Table(name = "class_sections")
public class ClassSection extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "class_section_id")
    private Long classSectionId;

    @Column(name = "section_code", nullable = false, length = 30)
    private String sectionCode;

    @Column(name = "section_name", nullable = false, length = 120)
    private String sectionName;

    @Column(name = "program_id", nullable = false)
    private Long programId;

    @Column(name = "academic_year_id", nullable = false)
    private Long academicYearId;

    @Column(name = "semester_id", nullable = false)
    private Long semesterId;

    @Column(name = "year_level", nullable = false)
    private Byte yearLevel;

    @Column(name = "room_id")
    private Long roomId;

    @Column(name = "shift_id", nullable = false)
    private Long shiftId;

    @Column(name = "advisor_teacher_id")
    private Long advisorTeacherId;

    @Column(name = "max_capacity", nullable = false)
    private Integer maxCapacity;

    @Column(name = "status", nullable = false, length = 20)
    private String status;

    public Long getClassSectionId() { return classSectionId; }
    public void setClassSectionId(Long classSectionId) { this.classSectionId = classSectionId; }
    public String getSectionCode() { return sectionCode; }
    public void setSectionCode(String sectionCode) { this.sectionCode = sectionCode; }
    public String getSectionName() { return sectionName; }
    public void setSectionName(String sectionName) { this.sectionName = sectionName; }
    public Long getProgramId() { return programId; }
    public void setProgramId(Long programId) { this.programId = programId; }
    public Long getAcademicYearId() { return academicYearId; }
    public void setAcademicYearId(Long academicYearId) { this.academicYearId = academicYearId; }
    public Long getSemesterId() { return semesterId; }
    public void setSemesterId(Long semesterId) { this.semesterId = semesterId; }
    public Byte getYearLevel() { return yearLevel; }
    public void setYearLevel(Byte yearLevel) { this.yearLevel = yearLevel; }
    public Long getRoomId() { return roomId; }
    public void setRoomId(Long roomId) { this.roomId = roomId; }
    public Long getShiftId() { return shiftId; }
    public void setShiftId(Long shiftId) { this.shiftId = shiftId; }
    public Long getAdvisorTeacherId() { return advisorTeacherId; }
    public void setAdvisorTeacherId(Long advisorTeacherId) { this.advisorTeacherId = advisorTeacherId; }
    public Integer getMaxCapacity() { return maxCapacity; }
    public void setMaxCapacity(Integer maxCapacity) { this.maxCapacity = maxCapacity; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}