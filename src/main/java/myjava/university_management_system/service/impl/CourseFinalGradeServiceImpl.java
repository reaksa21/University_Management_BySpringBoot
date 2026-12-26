package myjava.university_management_system.service.impl;

import myjava.university_management_system.dto.academic.CourseFinalGradeDto;
import myjava.university_management_system.model.academic.AssessmentConfig;
import myjava.university_management_system.model.academic.CourseFinalGrade;
import myjava.university_management_system.model.academic.GradingScale;
import myjava.university_management_system.model.academic.Score;
import myjava.university_management_system.repository.AssessmentConfigRepository;
import myjava.university_management_system.repository.CourseFinalGradeRepository;
import myjava.university_management_system.repository.GradingScaleRepository;
import myjava.university_management_system.repository.ScoreRepository;
import myjava.university_management_system.service.CourseFinalGradeService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class CourseFinalGradeServiceImpl implements CourseFinalGradeService {

    private final CourseFinalGradeRepository finalGradeRepository;
    private final ScoreRepository scoreRepository;
    private final AssessmentConfigRepository assessmentConfigRepository;
    private final GradingScaleRepository gradingScaleRepository;

    public CourseFinalGradeServiceImpl(CourseFinalGradeRepository finalGradeRepository,
                                       ScoreRepository scoreRepository,
                                       AssessmentConfigRepository assessmentConfigRepository,
                                       GradingScaleRepository gradingScaleRepository) {
        this.finalGradeRepository = finalGradeRepository;
        this.scoreRepository = scoreRepository;
        this.assessmentConfigRepository = assessmentConfigRepository;
        this.gradingScaleRepository = gradingScaleRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<CourseFinalGradeDto> findAll() {
        return finalGradeRepository.findAllByOrderByFinalGradeIdDesc().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public CourseFinalGradeDto calculateAndSave(Long enrollmentId, Long courseAssignmentId) {
        List<AssessmentConfig> configs = assessmentConfigRepository.findByCourseAssignmentIdOrderByAssessmentConfigIdAsc(courseAssignmentId);
        List<Long> configIds = configs.stream().map(AssessmentConfig::getAssessmentConfigId).collect(Collectors.toList());
        List<Score> scores = scoreRepository.findByEnrollmentIdOrderByScoreIdAsc(enrollmentId);
        BigDecimal total = BigDecimal.ZERO;
        for (Score s : scores) {
            if (configIds.contains(s.getAssessmentConfigId()) && s.getWeightedScore() != null) {
                total = total.add(s.getWeightedScore());
            }
        }
        total = total.min(BigDecimal.valueOf(100));

        GradingScale matched = null;
        for (GradingScale gs : gradingScaleRepository.findAll()) {
            if (gs.getMinScore() != null && gs.getMaxScore() != null
                    && total.compareTo(gs.getMinScore()) >= 0
                    && total.compareTo(gs.getMaxScore()) <= 0) {
                matched = gs;
                break;
            }
        }

        CourseFinalGrade entity = finalGradeRepository
                .findByEnrollmentIdAndCourseAssignmentId(enrollmentId, courseAssignmentId)
                .orElseGet(CourseFinalGrade::new);
        entity.setEnrollmentId(enrollmentId);
        entity.setCourseAssignmentId(courseAssignmentId);
        entity.setTotalScore(total);
        entity.setLetterGrade(matched != null ? matched.getLetterGrade() : "F");
        entity.setGradePoint(matched != null ? matched.getGradePoint() : BigDecimal.ZERO);
        entity.setResultStatus(matched != null && matched.getStatusLabel() != null ? matched.getStatusLabel() : (matched != null && matched.getGradePoint().compareTo(BigDecimal.ZERO) > 0 ? "PASS" : "FAIL"));
        entity.setCountsInGpa(Boolean.TRUE);
        if (entity.getIsPublished() == null) {
            entity.setIsPublished(Boolean.FALSE);
        }
        entity.setCalculatedAt(LocalDateTime.now(ZoneOffset.UTC).withNano(0));
        return toDto(finalGradeRepository.save(entity));
    }

    @Override
    public CourseFinalGradeDto togglePublish(Long id) {
        CourseFinalGrade entity = finalGradeRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Final grade not found: " + id));
        entity.setIsPublished(!Boolean.TRUE.equals(entity.getIsPublished()));
        return toDto(finalGradeRepository.save(entity));
    }

    private CourseFinalGradeDto toDto(CourseFinalGrade entity) {
        CourseFinalGradeDto dto = new CourseFinalGradeDto();
        dto.setFinalGradeId(entity.getFinalGradeId());
        dto.setEnrollmentId(entity.getEnrollmentId());
        dto.setCourseAssignmentId(entity.getCourseAssignmentId());
        dto.setTotalScore(entity.getTotalScore());
        dto.setLetterGrade(entity.getLetterGrade());
        dto.setGradePoint(entity.getGradePoint());
        dto.setResultStatus(entity.getResultStatus());
        dto.setCountsInGpa(entity.getCountsInGpa());
        dto.setIsPublished(entity.getIsPublished());
        dto.setCalculatedAt(entity.getCalculatedAt());
        return dto;
    }
}