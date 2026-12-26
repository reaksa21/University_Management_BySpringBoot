package myjava.university_management_system.service;

import myjava.university_management_system.dto.academic.EnrollmentDto;

import java.util.List;

public interface EnrollmentService {

    List<EnrollmentDto> findAll();

    List<EnrollmentDto> findBySemester(Long semesterId);

    EnrollmentDto findById(Long id);

    EnrollmentDto create(EnrollmentDto dto);

    EnrollmentDto update(Long id, EnrollmentDto dto);

    void delete(Long id);
}