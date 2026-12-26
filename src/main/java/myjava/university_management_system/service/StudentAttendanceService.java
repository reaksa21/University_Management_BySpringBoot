package myjava.university_management_system.service;

import myjava.university_management_system.dto.attendance.StudentAttendanceDto;

import java.time.LocalDate;
import java.util.List;

public interface StudentAttendanceService {

    List<StudentAttendanceDto> findAll();

    List<StudentAttendanceDto> findByCourseAssignmentAndDate(Long courseAssignmentId, LocalDate sessionDate);

    List<StudentAttendanceDto> findByCourseAssignment(Long courseAssignmentId);

    StudentAttendanceDto findById(Long id);

    StudentAttendanceDto create(StudentAttendanceDto dto);

    StudentAttendanceDto update(Long id, StudentAttendanceDto dto);

    void delete(Long id);
}