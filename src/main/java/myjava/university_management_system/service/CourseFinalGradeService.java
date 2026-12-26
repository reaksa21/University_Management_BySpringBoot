package myjava.university_management_system.service;

import myjava.university_management_system.dto.academic.CourseFinalGradeDto;

import java.util.List;

public interface CourseFinalGradeService {

    List<CourseFinalGradeDto> findAll();

    CourseFinalGradeDto calculateAndSave(Long enrollmentId, Long courseAssignmentId);

    CourseFinalGradeDto togglePublish(Long id);
}