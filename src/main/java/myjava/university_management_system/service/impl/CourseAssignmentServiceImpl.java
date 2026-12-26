package myjava.university_management_system.service.impl;

import myjava.university_management_system.dto.academic.CourseAssignmentDto;
import myjava.university_management_system.model.academic.CourseAssignment;
import myjava.university_management_system.repository.CourseAssignmentRepository;
import myjava.university_management_system.service.CourseAssignmentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class CourseAssignmentServiceImpl implements CourseAssignmentService {

    private final CourseAssignmentRepository courseAssignmentRepository;

    public CourseAssignmentServiceImpl(CourseAssignmentRepository courseAssignmentRepository) {
        this.courseAssignmentRepository = courseAssignmentRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<CourseAssignmentDto> findAll() {
        return courseAssignmentRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<CourseAssignmentDto> findBySemester(Long semesterId) {
        return courseAssignmentRepository.findBySemesterIdOrderByCourseAssignmentIdAsc(semesterId).stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public CourseAssignmentDto findById(Long id) {
        return courseAssignmentRepository.findById(id).map(this::toDto).orElse(null);
    }

    @Override
    public CourseAssignmentDto create(CourseAssignmentDto dto) {
        CourseAssignment entity = new CourseAssignment();
        apply(dto, entity);
        return toDto(courseAssignmentRepository.save(entity));
    }

    @Override
    public CourseAssignmentDto update(Long id, CourseAssignmentDto dto) {
        CourseAssignment entity = courseAssignmentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("CourseAssignment not found: " + id));
        apply(dto, entity);
        return toDto(courseAssignmentRepository.save(entity));
    }

    @Override
    public void delete(Long id) {
        courseAssignmentRepository.deleteById(id);
    }

    private void apply(CourseAssignmentDto dto, CourseAssignment entity) {
        entity.setCourseId(dto.getCourseId());
        entity.setClassSectionId(dto.getClassSectionId());
        entity.setSemesterId(dto.getSemesterId());
        entity.setTeacherId(dto.getTeacherId());
        entity.setStatus(dto.getStatus());
    }

    private CourseAssignmentDto toDto(CourseAssignment entity) {
        CourseAssignmentDto dto = new CourseAssignmentDto();
        dto.setCourseAssignmentId(entity.getCourseAssignmentId());
        dto.setCourseId(entity.getCourseId());
        dto.setClassSectionId(entity.getClassSectionId());
        dto.setSemesterId(entity.getSemesterId());
        dto.setTeacherId(entity.getTeacherId());
        dto.setStatus(entity.getStatus());
        return dto;
    }
}