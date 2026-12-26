package myjava.university_management_system.service.impl;

import myjava.university_management_system.dto.academic.EnrollmentDto;
import myjava.university_management_system.model.academic.Enrollment;
import myjava.university_management_system.repository.EnrollmentRepository;
import myjava.university_management_system.service.EnrollmentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class EnrollmentServiceImpl implements EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;

    public EnrollmentServiceImpl(EnrollmentRepository enrollmentRepository) {
        this.enrollmentRepository = enrollmentRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<EnrollmentDto> findAll() {
        return enrollmentRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<EnrollmentDto> findBySemester(Long semesterId) {
        return enrollmentRepository.findBySemesterIdOrderByEnrollmentIdAsc(semesterId).stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public EnrollmentDto findById(Long id) {
        return enrollmentRepository.findById(id).map(this::toDto).orElse(null);
    }

    @Override
    public EnrollmentDto create(EnrollmentDto dto) {
        Enrollment entity = new Enrollment();
        apply(dto, entity);
        return toDto(enrollmentRepository.save(entity));
    }

    @Override
    public EnrollmentDto update(Long id, EnrollmentDto dto) {
        Enrollment entity = enrollmentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Enrollment not found: " + id));
        apply(dto, entity);
        return toDto(enrollmentRepository.save(entity));
    }

    @Override
    public void delete(Long id) {
        enrollmentRepository.deleteById(id);
    }

    private void apply(EnrollmentDto dto, Enrollment entity) {
        entity.setStudentId(dto.getStudentId());
        entity.setClassSectionId(dto.getClassSectionId());
        entity.setSemesterId(dto.getSemesterId());
        entity.setEnrolledDate(dto.getEnrolledDate());
        entity.setStatus(dto.getStatus());
    }

    private EnrollmentDto toDto(Enrollment entity) {
        EnrollmentDto dto = new EnrollmentDto();
        dto.setEnrollmentId(entity.getEnrollmentId());
        dto.setStudentId(entity.getStudentId());
        dto.setClassSectionId(entity.getClassSectionId());
        dto.setSemesterId(entity.getSemesterId());
        dto.setEnrolledDate(entity.getEnrolledDate());
        dto.setStatus(entity.getStatus());
        return dto;
    }
}