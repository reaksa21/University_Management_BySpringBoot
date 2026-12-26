package myjava.university_management_system.service;

import myjava.university_management_system.dto.academic.CourseDto;

import java.util.List;

public interface CourseService {

    List<CourseDto> findAll();

    List<CourseDto> findByProgram(Long programId);

    CourseDto findById(Long id);

    CourseDto create(CourseDto dto);

    CourseDto update(Long id, CourseDto dto);

    void delete(Long id);
}