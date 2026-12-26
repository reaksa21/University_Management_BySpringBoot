package myjava.university_management_system.service.impl;

import myjava.university_management_system.dto.academic.Phase4SetupDtos.AcademicYearResponse;
import myjava.university_management_system.dto.academic.Phase4SetupDtos.AssessmentTypeResponse;
import myjava.university_management_system.dto.academic.Phase4SetupDtos.RoomResponse;
import myjava.university_management_system.dto.academic.Phase4SetupDtos.SemesterResponse;
import myjava.university_management_system.enums.RoomType;
import myjava.university_management_system.enums.TermStatus;
import myjava.university_management_system.model.academic.AcademicYear;
import myjava.university_management_system.model.academic.AssessmentType;
import myjava.university_management_system.model.academic.Room;
import myjava.university_management_system.model.academic.Semester;
import myjava.university_management_system.repository.AcademicYearRepository;
import myjava.university_management_system.repository.AssessmentTypeRepository;
import myjava.university_management_system.repository.RoomRepository;
import myjava.university_management_system.repository.SemesterRepository;
import myjava.university_management_system.service.Phase4SetupService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class Phase4SetupServiceImpl implements Phase4SetupService {

    private static final BigDecimal HUNDRED = new BigDecimal("100.00");

    private final AcademicYearRepository academicYearRepository;
    private final SemesterRepository semesterRepository;
    private final RoomRepository roomRepository;
    private final AssessmentTypeRepository assessmentTypeRepository;

    public Phase4SetupServiceImpl(AcademicYearRepository academicYearRepository,
                                  SemesterRepository semesterRepository,
                                  RoomRepository roomRepository,
                                  AssessmentTypeRepository assessmentTypeRepository) {
        this.academicYearRepository = academicYearRepository;
        this.semesterRepository = semesterRepository;
        this.roomRepository = roomRepository;
        this.assessmentTypeRepository = assessmentTypeRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<AcademicYearResponse> findAllAcademicYears() {
        return academicYearRepository.findAllByOrderByStartDateDesc().stream()
                .map(y -> new AcademicYearResponse(
                        y.getAcademicYearId(),
                        y.getYearCode(),
                        y.getStartDate(),
                        y.getEndDate(),
                        y.isCurrent(),
                        y.getStatus(),
                        y.getCreatedAt()
                ))
                .toList();
    }

    @Override
    public void createAcademicYear(String yearCode, LocalDate startDate, LocalDate endDate, TermStatus status) {
        String code = normalizeCode(yearCode, 20, "Year code");
        validateDateRange(startDate, endDate);
        if (status == null) {
            throw new IllegalArgumentException("Status is required.");
        }
        if (academicYearRepository.existsByYearCodeIgnoreCase(code)) {
            throw new IllegalArgumentException("Academic year code '" + code + "' already exists.");
        }
        academicYearRepository.save(new AcademicYear(code, startDate, endDate, status));
    }

    @Override
    public void updateAcademicYearStatus(Long academicYearId, TermStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("Status is required.");
        }
        AcademicYear year = academicYearRepository.findById(academicYearId)
                .orElseThrow(() -> new IllegalArgumentException("Academic year not found."));
        if (year.isCurrent() && status == TermStatus.CLOSED) {
            throw new IllegalArgumentException("Switch the current academic year before closing this one.");
        }
        year.setStatus(status);
        academicYearRepository.save(year);
    }

    @Override
    public void setCurrentAcademicYear(Long academicYearId) {
        AcademicYear check = academicYearRepository.findById(academicYearId)
                .orElseThrow(() -> new IllegalArgumentException("Academic year not found."));
        if (check.getStatus() == TermStatus.CLOSED) {
            throw new IllegalArgumentException("Cannot set a CLOSED academic year as current.");
        }
        academicYearRepository.clearAllCurrent();
        AcademicYear target = academicYearRepository.findById(academicYearId)
                .orElseThrow(() -> new IllegalArgumentException("Academic year not found."));
        target.setCurrent(true);
        target.setStatus(TermStatus.ACTIVE);
        academicYearRepository.save(target);
    }

    @Override
    public void deleteAcademicYear(Long academicYearId) {
        AcademicYear year = academicYearRepository.findById(academicYearId)
                .orElseThrow(() -> new IllegalArgumentException("Academic year not found."));
        if (year.isCurrent()) {
            throw new IllegalStateException("Cannot delete the current academic year.");
        }
        if (semesterRepository.existsByAcademicYear_AcademicYearId(academicYearId)) {
            throw new IllegalStateException("Cannot delete this academic year because semesters belong to it.");
        }
        academicYearRepository.delete(year);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SemesterResponse> findAllSemesters() {
        return semesterRepository.findAllWithAcademicYear().stream()
                .map(s -> new SemesterResponse(
                        s.getSemesterId(),
                        s.getAcademicYear().getAcademicYearId(),
                        s.getAcademicYear().getYearCode(),
                        s.getSemesterNo(),
                        s.getSemesterName(),
                        s.getStartDate(),
                        s.getEndDate(),
                        s.isCurrent(),
                        s.getStatus(),
                        s.getCreatedAt()
                ))
                .toList();
    }

    @Override
    public void createSemester(Long academicYearId, int semesterNo, String semesterName,
                               LocalDate startDate, LocalDate endDate, TermStatus status) {
        if (semesterNo < 1 || semesterNo > 4) {
            throw new IllegalArgumentException("Semester number must be between 1 and 4.");
        }
        String name = requireText(semesterName, 60, "Semester name");
        validateDateRange(startDate, endDate);
        if (status == null) {
            throw new IllegalArgumentException("Status is required.");
        }
        AcademicYear year = academicYearRepository.findById(academicYearId)
                .orElseThrow(() -> new IllegalArgumentException("Selected academic year not found."));
        if (startDate.isBefore(year.getStartDate()) || endDate.isAfter(year.getEndDate())) {
            throw new IllegalArgumentException("Semester dates must fall within "
                    + year.getYearCode() + " (" + year.getStartDate() + " to " + year.getEndDate() + ").");
        }
        Byte semNoByte = (byte) semesterNo;
        if (semesterRepository.existsByAcademicYear_AcademicYearIdAndSemesterNo(academicYearId, semNoByte)) {
            throw new IllegalArgumentException("Semester " + semesterNo + " already exists for " + year.getYearCode() + ".");
        }
        semesterRepository.save(new Semester(year, semNoByte, name, startDate, endDate, status));
    }

    @Override
    public void updateSemesterStatus(Long semesterId, TermStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("Status is required.");
        }
        Semester semester = semesterRepository.findById(semesterId)
                .orElseThrow(() -> new IllegalArgumentException("Semester not found."));
        if (semester.isCurrent() && status == TermStatus.CLOSED) {
            throw new IllegalArgumentException("Switch the current semester before closing this one.");
        }
        semester.setStatus(status);
        semesterRepository.save(semester);
    }

    @Override
    public void setCurrentSemester(Long semesterId) {
        Semester check = semesterRepository.findById(semesterId)
                .orElseThrow(() -> new IllegalArgumentException("Semester not found."));
        if (check.getStatus() == TermStatus.CLOSED) {
            throw new IllegalArgumentException("Cannot set a CLOSED semester as current.");
        }
        Long parentYearId = check.getAcademicYear().getAcademicYearId();
        AcademicYear parentCheck = academicYearRepository.findById(parentYearId)
                .orElseThrow(() -> new IllegalArgumentException("Parent academic year not found."));
        if (parentCheck.getStatus() == TermStatus.CLOSED) {
            throw new IllegalArgumentException("Cannot set a semester current inside a CLOSED academic year.");
        }

        semesterRepository.clearAllCurrent();
        academicYearRepository.clearAllCurrent();

        AcademicYear parentYear = academicYearRepository.findById(parentYearId)
                .orElseThrow(() -> new IllegalArgumentException("Parent academic year not found."));
        parentYear.setCurrent(true);
        parentYear.setStatus(TermStatus.ACTIVE);
        academicYearRepository.save(parentYear);

        Semester target = semesterRepository.findById(semesterId)
                .orElseThrow(() -> new IllegalArgumentException("Semester not found."));
        target.setCurrent(true);
        target.setStatus(TermStatus.ACTIVE);
        semesterRepository.save(target);
    }

    @Override
    public void deleteSemester(Long semesterId) {
        Semester semester = semesterRepository.findById(semesterId)
                .orElseThrow(() -> new IllegalArgumentException("Semester not found."));
        if (semester.isCurrent()) {
            throw new IllegalStateException("Cannot delete the current semester.");
        }
        semesterRepository.delete(semester);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoomResponse> findAllRooms() {
        return roomRepository.findAllByOrderByRoomCodeAsc().stream()
                .map(r -> new RoomResponse(
                        r.getRoomId(),
                        r.getRoomCode(),
                        r.getBuildingName(),
                        r.getFloorNo(),
                        r.getCapacity(),
                        r.getRoomType(),
                        r.isActive()
                ))
                .toList();
    }

    @Override
    public void createRoom(String roomCode, String buildingName, String floorNo, int capacity, RoomType roomType) {
        String code = normalizeCode(roomCode, 30, "Room code");
        String building = optionalText(buildingName, 100, "Building name");
        String floor = optionalText(floorNo, 20, "Floor number");
        if (capacity <= 0) {
            throw new IllegalArgumentException("Room capacity must be greater than 0.");
        }
        if (roomType == null) {
            throw new IllegalArgumentException("Room type is required.");
        }
        if (roomRepository.existsByRoomCodeIgnoreCase(code)) {
            throw new IllegalArgumentException("Room code '" + code + "' already exists.");
        }
        roomRepository.save(new Room(code, building, floor, capacity, roomType));
    }

    @Override
    public void updateRoom(Long roomId, String buildingName, String floorNo, int capacity, RoomType roomType) {
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new IllegalArgumentException("Room not found."));
        String building = optionalText(buildingName, 100, "Building name");
        String floor = optionalText(floorNo, 20, "Floor number");
        if (capacity <= 0) {
            throw new IllegalArgumentException("Room capacity must be greater than 0.");
        }
        if (roomType == null) {
            throw new IllegalArgumentException("Room type is required.");
        }
        room.setBuildingName(building);
        room.setFloorNo(floor);
        room.setCapacity(capacity);
        room.setRoomType(roomType);
        roomRepository.save(room);
    }

    @Override
    public void toggleRoom(Long roomId) {
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new IllegalArgumentException("Room not found."));
        room.setActive(!room.isActive());
        roomRepository.save(room);
    }

    @Override
    public void deleteRoom(Long roomId) {
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new IllegalArgumentException("Room not found."));
        roomRepository.delete(room);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AssessmentTypeResponse> findAllAssessmentTypes() {
        return assessmentTypeRepository.findAllByOrderBySortOrderAscTypeCodeAsc().stream()
                .map(a -> new AssessmentTypeResponse(
                        a.getAssessmentTypeId(),
                        a.getTypeCode(),
                        a.getTypeName(),
                        a.getDefaultWeight(),
                        a.isAttendanceSynced(),
                        a.getSortOrder(),
                        a.isActive()
                ))
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public BigDecimal calculateActiveDefaultWeightTotal() {
        return assessmentTypeRepository.findByActiveTrueOrderBySortOrderAscTypeCodeAsc().stream()
                .map(AssessmentType::getDefaultWeight)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public void createAssessmentType(String typeCode, String typeName, BigDecimal defaultWeight,
                                     boolean attendanceSynced, int sortOrder) {
        String code = normalizeCode(typeCode, 30, "Type code");
        String name = requireText(typeName, 80, "Type name");
        BigDecimal weight = normalizeWeight(defaultWeight);
        if (assessmentTypeRepository.existsByTypeCodeIgnoreCase(code)) {
            throw new IllegalArgumentException("Assessment type code '" + code + "' already exists.");
        }
        assessmentTypeRepository.save(new AssessmentType(code, name, weight, attendanceSynced, sortOrder));
    }

    @Override
    public void updateAssessmentType(Long assessmentTypeId, String typeName, BigDecimal defaultWeight,
                                     boolean attendanceSynced, int sortOrder) {
        AssessmentType type = assessmentTypeRepository.findById(assessmentTypeId)
                .orElseThrow(() -> new IllegalArgumentException("Assessment type not found."));
        type.setTypeName(requireText(typeName, 80, "Type name"));
        type.setDefaultWeight(normalizeWeight(defaultWeight));
        type.setAttendanceSynced(attendanceSynced);
        type.setSortOrder(sortOrder);
        assessmentTypeRepository.save(type);
    }

    @Override
    public void toggleAssessmentType(Long assessmentTypeId) {
        AssessmentType type = assessmentTypeRepository.findById(assessmentTypeId)
                .orElseThrow(() -> new IllegalArgumentException("Assessment type not found."));
        type.setActive(!type.isActive());
        assessmentTypeRepository.save(type);
    }

    @Override
    public void deleteAssessmentType(Long assessmentTypeId) {
        AssessmentType type = assessmentTypeRepository.findById(assessmentTypeId)
                .orElseThrow(() -> new IllegalArgumentException("Assessment type not found."));
        assessmentTypeRepository.delete(type);
    }

    private void validateDateRange(LocalDate startDate, LocalDate endDate) {
        if (startDate == null || endDate == null) {
            throw new IllegalArgumentException("Start date and end date are required.");
        }
        if (!endDate.isAfter(startDate)) {
            throw new IllegalArgumentException("End date must be after start date.");
        }
    }

    private String normalizeCode(String value, int maxLen, String label) {
        return requireText(value, maxLen, label).toUpperCase();
    }

    private String requireText(String value, int maxLen, String label) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(label + " is required.");
        }
        String trimmed = value.trim();
        if (trimmed.length() > maxLen) {
            throw new IllegalArgumentException(label + " must not exceed " + maxLen + " characters.");
        }
        return trimmed;
    }

    private String optionalText(String value, int maxLen, String label) {
        if (value == null || value.isBlank()) {
            return null;
        }
        String trimmed = value.trim();
        if (trimmed.length() > maxLen) {
            throw new IllegalArgumentException(label + " must not exceed " + maxLen + " characters.");
        }
        return trimmed;
    }

    private BigDecimal normalizeWeight(BigDecimal weight) {
        if (weight == null) {
            throw new IllegalArgumentException("Default weight is required.");
        }
        if (weight.compareTo(BigDecimal.ZERO) < 0 || weight.compareTo(HUNDRED) > 0) {
            throw new IllegalArgumentException("Default weight must be between 0 and 100.");
        }
        if (weight.stripTrailingZeros().scale() > 2) {
            throw new IllegalArgumentException("Default weight supports at most 2 decimal places.");
        }
        return weight.setScale(2, RoundingMode.HALF_UP);
    }
}