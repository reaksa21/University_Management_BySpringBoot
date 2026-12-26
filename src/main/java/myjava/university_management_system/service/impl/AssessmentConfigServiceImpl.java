package myjava.university_management_system.service.impl;

import myjava.university_management_system.dto.academic.AssessmentConfigDto;
import myjava.university_management_system.model.academic.AssessmentConfig;
import myjava.university_management_system.repository.AssessmentConfigRepository;
import myjava.university_management_system.service.AssessmentConfigService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class AssessmentConfigServiceImpl implements AssessmentConfigService {

    private final AssessmentConfigRepository repository;

    public AssessmentConfigServiceImpl(AssessmentConfigRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<AssessmentConfigDto> findAll() {
        return repository.findAllByOrderByCourseAssignmentIdAscAssessmentConfigIdAsc().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<AssessmentConfigDto> findByCourseAssignment(Long courseAssignmentId) {
        return repository.findByCourseAssignmentIdOrderByAssessmentConfigIdAsc(courseAssignmentId).stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public AssessmentConfigDto findById(Long id) {
        return repository.findById(id).map(this::toDto).orElse(null);
    }

    @Override
    public AssessmentConfigDto create(AssessmentConfigDto dto) {
        AssessmentConfig entity = new AssessmentConfig();
        apply(dto, entity);
        return toDto(repository.save(entity));
    }

    @Override
    public AssessmentConfigDto update(Long id, AssessmentConfigDto dto) {
        AssessmentConfig entity = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Assessment config not found: " + id));
        apply(dto, entity);
        return toDto(repository.save(entity));
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    private void apply(AssessmentConfigDto dto, AssessmentConfig entity) {
        entity.setCourseAssignmentId(dto.getCourseAssignmentId());
        entity.setAssessmentTypeId(dto.getAssessmentTypeId());
        entity.setWeightPercent(dto.getWeightPercent());
        entity.setMaxRawScore(dto.getMaxRawScore());
    }

    private AssessmentConfigDto toDto(AssessmentConfig entity) {
        AssessmentConfigDto dto = new AssessmentConfigDto();
        dto.setAssessmentConfigId(entity.getAssessmentConfigId());
        dto.setCourseAssignmentId(entity.getCourseAssignmentId());
        dto.setAssessmentTypeId(entity.getAssessmentTypeId());
        dto.setWeightPercent(entity.getWeightPercent());
        dto.setMaxRawScore(entity.getMaxRawScore());
        return dto;
    }
}