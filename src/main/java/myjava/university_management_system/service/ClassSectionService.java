package myjava.university_management_system.service;

import myjava.university_management_system.dto.academic.ClassSectionDto;

import java.util.List;

public interface ClassSectionService {

    List<ClassSectionDto> findAll();

    List<ClassSectionDto> findBySemester(Long semesterId);

    ClassSectionDto findById(Long id);

    ClassSectionDto create(ClassSectionDto dto);

    ClassSectionDto update(Long id, ClassSectionDto dto);

    void delete(Long id);
}