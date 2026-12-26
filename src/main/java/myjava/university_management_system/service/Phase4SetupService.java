package myjava.university_management_system.service;

import myjava.university_management_system.dto.academic.Phase4SetupDtos.AcademicYearResponse;
import myjava.university_management_system.dto.academic.Phase4SetupDtos.AssessmentTypeResponse;
import myjava.university_management_system.dto.academic.Phase4SetupDtos.RoomResponse;
import myjava.university_management_system.dto.academic.Phase4SetupDtos.SemesterResponse;
import myjava.university_management_system.enums.RoomType;
import myjava.university_management_system.enums.TermStatus;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface Phase4SetupService {

    List<AcademicYearResponse> findAllAcademicYears();

    void createAcademicYear(String yearCode, LocalDate startDate, LocalDate endDate, TermStatus status);

    void updateAcademicYearStatus(Long academicYearId, TermStatus status);

    void setCurrentAcademicYear(Long academicYearId);

    void deleteAcademicYear(Long academicYearId);

    List<SemesterResponse> findAllSemesters();

    void createSemester(Long academicYearId, int semesterNo, String semesterName,
                        LocalDate startDate, LocalDate endDate, TermStatus status);

    void updateSemesterStatus(Long semesterId, TermStatus status);

    void setCurrentSemester(Long semesterId);

    void deleteSemester(Long semesterId);

    List<RoomResponse> findAllRooms();

    void createRoom(String roomCode, String buildingName, String floorNo, int capacity, RoomType roomType);

    void updateRoom(Long roomId, String buildingName, String floorNo, int capacity, RoomType roomType);

    void toggleRoom(Long roomId);

    void deleteRoom(Long roomId);

    List<AssessmentTypeResponse> findAllAssessmentTypes();

    BigDecimal calculateActiveDefaultWeightTotal();

    void createAssessmentType(String typeCode, String typeName, BigDecimal defaultWeight,
                              boolean attendanceSynced, int sortOrder);

    void updateAssessmentType(Long assessmentTypeId, String typeName, BigDecimal defaultWeight,
                              boolean attendanceSynced, int sortOrder);

    void toggleAssessmentType(Long assessmentTypeId);

    void deleteAssessmentType(Long assessmentTypeId);
}