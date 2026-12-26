package myjava.university_management_system.service.impl;

import myjava.university_management_system.dto.academic.ClassScheduleDto;
import myjava.university_management_system.model.academic.ClassSchedule;
import myjava.university_management_system.repository.ClassScheduleRepository;
import myjava.university_management_system.service.ClassScheduleService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ClassScheduleServiceImpl implements ClassScheduleService {

    private final ClassScheduleRepository classScheduleRepository;

    public ClassScheduleServiceImpl(ClassScheduleRepository classScheduleRepository) {
        this.classScheduleRepository = classScheduleRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClassScheduleDto> findAll() {
        return classScheduleRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClassScheduleDto> findByCourseAssignment(Long courseAssignmentId) {
        return classScheduleRepository.findByCourseAssignmentIdOrderByDayOfWeekAscStartTimeAsc(courseAssignmentId).stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public ClassScheduleDto findById(Long id) {
        return classScheduleRepository.findById(id).map(this::toDto).orElse(null);
    }

    @Override
    public ClassScheduleDto create(ClassScheduleDto dto) {
        ClassSchedule entity = new ClassSchedule();
        apply(dto, entity);
        return toDto(classScheduleRepository.save(entity));
    }

    @Override
    public ClassScheduleDto update(Long id, ClassScheduleDto dto) {
        ClassSchedule entity = classScheduleRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("ClassSchedule not found: " + id));
        apply(dto, entity);
        return toDto(classScheduleRepository.save(entity));
    }

    @Override
    public void delete(Long id) {
        classScheduleRepository.deleteById(id);
    }

    private void apply(ClassScheduleDto dto, ClassSchedule entity) {
        entity.setCourseAssignmentId(dto.getCourseAssignmentId());
        entity.setRoomId(dto.getRoomId());
        entity.setDayOfWeek(dto.getDayOfWeek());
        entity.setStartTime(dto.getStartTime());
        entity.setEndTime(dto.getEndTime());
    }

    private ClassScheduleDto toDto(ClassSchedule entity) {
        ClassScheduleDto dto = new ClassScheduleDto();
        dto.setScheduleId(entity.getScheduleId());
        dto.setCourseAssignmentId(entity.getCourseAssignmentId());
        dto.setRoomId(entity.getRoomId());
        dto.setDayOfWeek(entity.getDayOfWeek());
        dto.setStartTime(entity.getStartTime());
        dto.setEndTime(entity.getEndTime());
        return dto;
    }
}