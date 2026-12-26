package myjava.university_management_system.service;

import myjava.university_management_system.dto.academic.CourseAssignmentDto;

import java.util.List;

public interface CourseAssignmentService {

    List<CourseAssignmentDto> findAll();

    List<CourseAssignmentDto> findBySemester(Long semesterId);

    CourseAssignmentDto findById(Long id);

    CourseAssignmentDto create(CourseAssignmentDto dto);

    CourseAssignmentDto update(Long id, CourseAssignmentDto dto);

    void delete(Long id);
}