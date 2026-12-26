package myjava.university_management_system.service;

import myjava.university_management_system.dto.finance.FeeStructureDto;

import java.util.List;

public interface FeeStructureService {
    List<FeeStructureDto> findAll();
    FeeStructureDto create(FeeStructureDto dto);
    FeeStructureDto update(Long id, FeeStructureDto dto);
    void delete(Long id);
}