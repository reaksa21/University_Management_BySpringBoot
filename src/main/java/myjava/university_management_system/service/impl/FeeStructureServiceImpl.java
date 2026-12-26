package myjava.university_management_system.service.impl;

import myjava.university_management_system.dto.finance.FeeStructureDto;
import myjava.university_management_system.model.finance.FeeStructure;
import myjava.university_management_system.repository.FeeStructureRepository;
import myjava.university_management_system.service.FeeStructureService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class FeeStructureServiceImpl implements FeeStructureService {

    private final FeeStructureRepository repository;

    public FeeStructureServiceImpl(FeeStructureRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<FeeStructureDto> findAll() {
        return repository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public FeeStructureDto create(FeeStructureDto dto) {
        FeeStructure entity = new FeeStructure();
        apply(dto, entity);
        return toDto(repository.save(entity));
    }

    @Override
    public FeeStructureDto update(Long id, FeeStructureDto dto) {
        FeeStructure entity = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Fee structure not found: " + id));
        apply(dto, entity);
        return toDto(repository.save(entity));
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    private void apply(FeeStructureDto dto, FeeStructure e) {
        e.setFeeCode(dto.getFeeCode());
        e.setProgramId(dto.getProgramId());
        e.setSemesterId(dto.getSemesterId());
        e.setYearLevel(dto.getYearLevel());
        e.setFeeName(dto.getFeeName());
        e.setTuitionAmount(dto.getTuitionAmount() == null ? BigDecimal.ZERO : dto.getTuitionAmount());
        e.setRegistrationFee(dto.getRegistrationFee() == null ? BigDecimal.ZERO : dto.getRegistrationFee());
        e.setLabOtherFee(dto.getLabOtherFee() == null ? BigDecimal.ZERO : dto.getLabOtherFee());
        e.setCurrencyCode(dto.getCurrencyCode() == null || dto.getCurrencyCode().isBlank() ? "USD" : dto.getCurrencyCode());
        e.setDefaultDueDate(dto.getDefaultDueDate());
        e.setIsActive(dto.getIsActive() == null ? Boolean.TRUE : dto.getIsActive());
    }

    private FeeStructureDto toDto(FeeStructure e) {
        FeeStructureDto dto = new FeeStructureDto();
        dto.setFeeStructureId(e.getFeeStructureId());
        dto.setFeeCode(e.getFeeCode());
        dto.setProgramId(e.getProgramId());
        dto.setSemesterId(e.getSemesterId());
        dto.setYearLevel(e.getYearLevel());
        dto.setFeeName(e.getFeeName());
        dto.setTuitionAmount(e.getTuitionAmount());
        dto.setRegistrationFee(e.getRegistrationFee());
        dto.setLabOtherFee(e.getLabOtherFee());
        dto.setCurrencyCode(e.getCurrencyCode());
        dto.setDefaultDueDate(e.getDefaultDueDate());
        dto.setIsActive(e.getIsActive());
        return dto;
    }
}