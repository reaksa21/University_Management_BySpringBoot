package myjava.university_management_system.service;

import myjava.university_management_system.dto.academic.AssessmentConfigDto;

import java.util.List;

public interface AssessmentConfigService {

    List<AssessmentConfigDto> findAll();

    List<AssessmentConfigDto> findByCourseAssignment(Long courseAssignmentId);

    AssessmentConfigDto findById(Long id);

    AssessmentConfigDto create(AssessmentConfigDto dto);

    AssessmentConfigDto update(Long id, AssessmentConfigDto dto);

    void delete(Long id);
}