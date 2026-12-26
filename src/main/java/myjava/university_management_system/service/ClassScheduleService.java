package myjava.university_management_system.service;

import myjava.university_management_system.dto.academic.ClassScheduleDto;

import java.util.List;

public interface ClassScheduleService {

    List<ClassScheduleDto> findAll();

    List<ClassScheduleDto> findByCourseAssignment(Long courseAssignmentId);

    ClassScheduleDto findById(Long id);

    ClassScheduleDto create(ClassScheduleDto dto);

    ClassScheduleDto update(Long id, ClassScheduleDto dto);

    void delete(Long id);
}