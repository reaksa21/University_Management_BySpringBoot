package myjava.university_management_system.dto.academic;

import myjava.university_management_system.enums.RoomType;
import myjava.university_management_system.enums.TermStatus;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public final class Phase4SetupDtos {

    private Phase4SetupDtos() {
    }

    public record AcademicYearResponse(
            Long academicYearId,
            String yearCode,
            LocalDate startDate,
            LocalDate endDate,
            boolean current,
            TermStatus status,
            LocalDateTime createdAt
    ) {
    }

    public record SemesterResponse(
            Long semesterId,
            Long academicYearId,
            String yearCode,
            int semesterNo,
            String semesterName,
            LocalDate startDate,
            LocalDate endDate,
            boolean current,
            TermStatus status,
            LocalDateTime createdAt
    ) {
    }

    public record RoomResponse(
            Long roomId,
            String roomCode,
            String buildingName,
            String floorNo,
            int capacity,
            RoomType roomType,
            boolean active
    ) {
    }

    public record AssessmentTypeResponse(
            Long assessmentTypeId,
            String typeCode,
            String typeName,
            BigDecimal defaultWeight,
            boolean attendanceSynced,
            int sortOrder,
            boolean active
    ) {
    }
}