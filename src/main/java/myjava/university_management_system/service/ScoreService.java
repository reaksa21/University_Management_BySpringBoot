package myjava.university_management_system.service;

import myjava.university_management_system.dto.academic.ScoreDto;

import java.util.List;

public interface ScoreService {

    List<ScoreDto> findAll();

    List<ScoreDto> findByEnrollment(Long enrollmentId);

    List<ScoreDto> findByAssessmentConfig(Long assessmentConfigId);

    ScoreDto findById(Long id);

    ScoreDto create(ScoreDto dto);

    ScoreDto update(Long id, ScoreDto dto);

    void delete(Long id);
}