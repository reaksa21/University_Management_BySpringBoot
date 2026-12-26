package myjava.university_management_system.service.impl;

import myjava.university_management_system.dto.attendance.StudentAttendanceDto;
import myjava.university_management_system.model.attendance.StudentAttendance;
import myjava.university_management_system.repository.StudentAttendanceRepository;
import myjava.university_management_system.service.StudentAttendanceService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class StudentAttendanceServiceImpl implements StudentAttendanceService {

    private final StudentAttendanceRepository repository;

    public StudentAttendanceServiceImpl(StudentAttendanceRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentAttendanceDto> findAll() {
        return repository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentAttendanceDto> findByCourseAssignmentAndDate(Long courseAssignmentId, LocalDate sessionDate) {
        return repository.findByCourseAssignmentIdAndSessionDateOrderByEnrollmentIdAsc(courseAssignmentId, sessionDate).stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentAttendanceDto> findByCourseAssignment(Long courseAssignmentId) {
        return repository.findByCourseAssignmentIdOrderBySessionDateDescStudentAttendanceIdDesc(courseAssignmentId).stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public StudentAttendanceDto findById(Long id) {
        return repository.findById(id).map(this::toDto).orElse(null);
    }

    @Override
    public StudentAttendanceDto create(StudentAttendanceDto dto) {
        StudentAttendance entity = new StudentAttendance();
        apply(dto, entity);
        return toDto(repository.save(entity));
    }

    @Override
    public StudentAttendanceDto update(Long id, StudentAttendanceDto dto) {
        StudentAttendance entity = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Attendance not found: " + id));
        apply(dto, entity);
        return toDto(repository.save(entity));
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    private void apply(StudentAttendanceDto dto, StudentAttendance entity) {
        entity.setEnrollmentId(dto.getEnrollmentId());
        entity.setCourseAssignmentId(dto.getCourseAssignmentId());
        entity.setSessionDate(dto.getSessionDate());
        entity.setSessionSlot(dto.getSessionSlot());
        entity.setStatus(dto.getStatus());
        entity.setRemark(dto.getRemark());
        entity.setRecordedBy(dto.getRecordedBy() == null ? 1L : dto.getRecordedBy());
    }

    private StudentAttendanceDto toDto(StudentAttendance entity) {
        StudentAttendanceDto dto = new StudentAttendanceDto();
        dto.setStudentAttendanceId(entity.getStudentAttendanceId());
        dto.setEnrollmentId(entity.getEnrollmentId());
        dto.setCourseAssignmentId(entity.getCourseAssignmentId());
        dto.setSessionDate(entity.getSessionDate());
        dto.setSessionSlot(entity.getSessionSlot());
        dto.setStatus(entity.getStatus());
        dto.setRemark(entity.getRemark());
        dto.setRecordedBy(entity.getRecordedBy());
        return dto;
    }
}