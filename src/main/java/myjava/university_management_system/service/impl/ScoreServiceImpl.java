package myjava.university_management_system.service.impl;

import myjava.university_management_system.dto.academic.ScoreDto;
import myjava.university_management_system.model.academic.AssessmentConfig;
import myjava.university_management_system.model.academic.Score;
import myjava.university_management_system.repository.AssessmentConfigRepository;
import myjava.university_management_system.repository.ScoreRepository;
import myjava.university_management_system.service.ScoreService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ScoreServiceImpl implements ScoreService {

    private final ScoreRepository scoreRepository;
    private final AssessmentConfigRepository assessmentConfigRepository;

    public ScoreServiceImpl(ScoreRepository scoreRepository, AssessmentConfigRepository assessmentConfigRepository) {
        this.scoreRepository = scoreRepository;
        this.assessmentConfigRepository = assessmentConfigRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ScoreDto> findAll() {
        return scoreRepository.findAllByOrderByScoreIdDesc().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ScoreDto> findByEnrollment(Long enrollmentId) {
        return scoreRepository.findByEnrollmentIdOrderByScoreIdAsc(enrollmentId).stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ScoreDto> findByAssessmentConfig(Long assessmentConfigId) {
        return scoreRepository.findByAssessmentConfigIdOrderByScoreIdAsc(assessmentConfigId).stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public ScoreDto findById(Long id) {
        return scoreRepository.findById(id).map(this::toDto).orElse(null);
    }

    @Override
    public ScoreDto create(ScoreDto dto) {
        Score entity = new Score();
        applyAndCalculate(dto, entity);
        return toDto(scoreRepository.save(entity));
    }

    @Override
    public ScoreDto update(Long id, ScoreDto dto) {
        Score entity = scoreRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Score not found: " + id));
        applyAndCalculate(dto, entity);
        return toDto(scoreRepository.save(entity));
    }

    @Override
    public void delete(Long id) {
        scoreRepository.deleteById(id);
    }

    private void applyAndCalculate(ScoreDto dto, Score entity) {
        AssessmentConfig config = assessmentConfigRepository.findById(dto.getAssessmentConfigId())
                .orElseThrow(() -> new IllegalArgumentException("Assessment config not found: " + dto.getAssessmentConfigId()));
        BigDecimal weight = config.getWeightPercent() == null ? BigDecimal.ZERO : config.getWeightPercent();
        BigDecimal maxRaw = config.getMaxRawScore() == null ? BigDecimal.ZERO : config.getMaxRawScore();
        BigDecimal raw = dto.getRawScore() == null ? BigDecimal.ZERO : dto.getRawScore();
        BigDecimal weighted = BigDecimal.ZERO;
        if (maxRaw.compareTo(BigDecimal.ZERO) > 0) {
            weighted = raw.multiply(weight).divide(maxRaw, 2, RoundingMode.HALF_UP);
        }
        entity.setEnrollmentId(dto.getEnrollmentId());
        entity.setAssessmentConfigId(dto.getAssessmentConfigId());
        entity.setRawScore(dto.getRawScore());
        entity.setWeightSnapshot(weight);
        entity.setWeightedScore(weighted);
        entity.setRemark(dto.getRemark());
        entity.setGradedBy(dto.getGradedBy() == null ? 1L : dto.getGradedBy());
        entity.setGradedAt(LocalDateTime.now(ZoneOffset.UTC).withNano(0));
    }

    private ScoreDto toDto(Score entity) {
        ScoreDto dto = new ScoreDto();
        dto.setScoreId(entity.getScoreId());
        dto.setEnrollmentId(entity.getEnrollmentId());
        dto.setAssessmentConfigId(entity.getAssessmentConfigId());
        dto.setRawScore(entity.getRawScore());
        dto.setWeightSnapshot(entity.getWeightSnapshot());
        dto.setWeightedScore(entity.getWeightedScore());
        dto.setRemark(entity.getRemark());
        dto.setGradedBy(entity.getGradedBy());
        dto.setGradedAt(entity.getGradedAt());
        return dto;
    }
}