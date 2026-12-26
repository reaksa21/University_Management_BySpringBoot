package myjava.university_management_system.service.impl;

import myjava.university_management_system.dto.academic.CourseDto;
import myjava.university_management_system.model.academic.Course;
import myjava.university_management_system.repository.CourseRepository;
import myjava.university_management_system.service.CourseService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;

    public CourseServiceImpl(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<CourseDto> findAll() {
        return courseRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<CourseDto> findByProgram(Long programId) {
        return courseRepository.findByProgramIdOrderByCourseCodeAsc(programId).stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public CourseDto findById(Long id) {
        return courseRepository.findById(id).map(this::toDto).orElse(null);
    }

    @Override
    public CourseDto create(CourseDto dto) {
        Course entity = new Course();
        apply(dto, entity);
        return toDto(courseRepository.save(entity));
    }

    @Override
    public CourseDto update(Long id, CourseDto dto) {
        Course entity = courseRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Course not found: " + id));
        apply(dto, entity);
        return toDto(courseRepository.save(entity));
    }

    @Override
    public void delete(Long id) {
        courseRepository.deleteById(id);
    }

    private void apply(CourseDto dto, Course entity) {
        entity.setProgramId(dto.getProgramId());
        entity.setCourseCode(dto.getCourseCode());
        entity.setCourseName(dto.getCourseName());
        entity.setYearLevel(dto.getYearLevel());
        entity.setDefaultSemesterNo(dto.getDefaultSemesterNo());
        entity.setCredits(dto.getCredits());
        entity.setDescription(dto.getDescription());
        entity.setIsActive(dto.getIsActive() == null ? Boolean.TRUE : dto.getIsActive());
    }

    private CourseDto toDto(Course entity) {
        CourseDto dto = new CourseDto();
        dto.setCourseId(entity.getCourseId());
        dto.setProgramId(entity.getProgramId());
        dto.setCourseCode(entity.getCourseCode());
        dto.setCourseName(entity.getCourseName());
        dto.setYearLevel(entity.getYearLevel());
        dto.setDefaultSemesterNo(entity.getDefaultSemesterNo());
        dto.setCredits(entity.getCredits());
        dto.setDescription(entity.getDescription());
        dto.setIsActive(entity.getIsActive());
        return dto;
    }
}