package myjava.university_management_system.service.impl;

import myjava.university_management_system.dto.academic.ClassSectionDto;
import myjava.university_management_system.model.academic.ClassSection;
import myjava.university_management_system.repository.ClassSectionRepository;
import myjava.university_management_system.service.ClassSectionService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ClassSectionServiceImpl implements ClassSectionService {

    private final ClassSectionRepository classSectionRepository;

    public ClassSectionServiceImpl(ClassSectionRepository classSectionRepository) {
        this.classSectionRepository = classSectionRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClassSectionDto> findAll() {
        return classSectionRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClassSectionDto> findBySemester(Long semesterId) {
        return classSectionRepository.findBySemesterIdOrderBySectionCodeAsc(semesterId).stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public ClassSectionDto findById(Long id) {
        return classSectionRepository.findById(id).map(this::toDto).orElse(null);
    }

    @Override
    public ClassSectionDto create(ClassSectionDto dto) {
        ClassSection entity = new ClassSection();
        apply(dto, entity);
        return toDto(classSectionRepository.save(entity));
    }

    @Override
    public ClassSectionDto update(Long id, ClassSectionDto dto) {
        ClassSection entity = classSectionRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("ClassSection not found: " + id));
        apply(dto, entity);
        return toDto(classSectionRepository.save(entity));
    }

    @Override
    public void delete(Long id) {
        classSectionRepository.deleteById(id);
    }

    private void apply(ClassSectionDto dto, ClassSection entity) {
        entity.setSectionCode(dto.getSectionCode());
        entity.setSectionName(dto.getSectionName());
        entity.setProgramId(dto.getProgramId());
        entity.setAcademicYearId(dto.getAcademicYearId());
        entity.setSemesterId(dto.getSemesterId());
        entity.setYearLevel(dto.getYearLevel());
        entity.setRoomId(dto.getRoomId());
        entity.setShiftId(dto.getShiftId());
        entity.setAdvisorTeacherId(dto.getAdvisorTeacherId());
        entity.setMaxCapacity(dto.getMaxCapacity());
        entity.setStatus(dto.getStatus());
    }

    private ClassSectionDto toDto(ClassSection entity) {
        ClassSectionDto dto = new ClassSectionDto();
        dto.setClassSectionId(entity.getClassSectionId());
        dto.setSectionCode(entity.getSectionCode());
        dto.setSectionName(entity.getSectionName());
        dto.setProgramId(entity.getProgramId());
        dto.setAcademicYearId(entity.getAcademicYearId());
        dto.setSemesterId(entity.getSemesterId());
        dto.setYearLevel(entity.getYearLevel());
        dto.setRoomId(entity.getRoomId());
        dto.setShiftId(entity.getShiftId());
        dto.setAdvisorTeacherId(entity.getAdvisorTeacherId());
        dto.setMaxCapacity(entity.getMaxCapacity());
        dto.setStatus(entity.getStatus());
        return dto;
    }
}