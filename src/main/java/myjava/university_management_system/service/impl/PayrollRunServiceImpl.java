package myjava.university_management_system.service.impl;

import myjava.university_management_system.dto.payroll.PayrollRunDto;
import myjava.university_management_system.model.payroll.PayrollRun;
import myjava.university_management_system.repository.PayrollRunRepository;
import myjava.university_management_system.service.PayrollRunService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class PayrollRunServiceImpl implements PayrollRunService {

    private final PayrollRunRepository repository;

    public PayrollRunServiceImpl(PayrollRunRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<PayrollRunDto> findAll() {
        return repository.findAllByOrderByPayrollRunIdDesc().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public PayrollRunDto create(PayrollRunDto dto) {
        PayrollRun entity = new PayrollRun();
        entity.setPayYear(dto.getPayYear());
        entity.setPayMonth(dto.getPayMonth());
        String period = dto.getPeriodCode();
        if (period == null || period.isBlank()) {
            period = String.format("%04d-%02d", dto.getPayYear(), dto.getPayMonth());
        }
        entity.setPeriodCode(period);
        entity.setStandardWorkingDays(dto.getStandardWorkingDays() == null ? BigDecimal.valueOf(26) : dto.getStandardWorkingDays());
        entity.setHoursPerDay(dto.getHoursPerDay() == null ? BigDecimal.valueOf(8) : dto.getHoursPerDay());
        entity.setOtRateMultiplier(dto.getOtRateMultiplier() == null ? BigDecimal.valueOf(1.5) : dto.getOtRateMultiplier());
        entity.setCurrencyCode(dto.getCurrencyCode() == null || dto.getCurrencyCode().isBlank() ? "USD" : dto.getCurrencyCode());
        entity.setTotalEmployees(0);
        entity.setTotalNetSalary(BigDecimal.ZERO);
        entity.setStatus("DRAFT");
        entity.setNotes(dto.getNotes());
        entity.setGeneratedBy(1L);
        return toDto(repository.save(entity));
    }

    @Override
    public PayrollRunDto updateStatus(Long id, String status) {
        PayrollRun entity = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Payroll run not found: " + id));
        entity.setStatus(status);
        LocalDateTime now = LocalDateTime.now(ZoneOffset.UTC).withNano(0);
        if ("APPROVED".equals(status)) {
            entity.setApprovedBy(1L);
            entity.setApprovedAt(now);
        } else if ("PAID".equals(status)) {
            entity.setPaidBy(1L);
            entity.setPaidAt(now);
        }
        return toDto(repository.save(entity));
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    private PayrollRunDto toDto(PayrollRun e) {
        PayrollRunDto dto = new PayrollRunDto();
        dto.setPayrollRunId(e.getPayrollRunId());
        dto.setPayYear(e.getPayYear());
        dto.setPayMonth(e.getPayMonth());
        dto.setPeriodCode(e.getPeriodCode());
        dto.setStandardWorkingDays(e.getStandardWorkingDays());
        dto.setHoursPerDay(e.getHoursPerDay());
        dto.setOtRateMultiplier(e.getOtRateMultiplier());
        dto.setCurrencyCode(e.getCurrencyCode());
        dto.setTotalEmployees(e.getTotalEmployees());
        dto.setTotalNetSalary(e.getTotalNetSalary());
        dto.setStatus(e.getStatus());
        dto.setNotes(e.getNotes());
        return dto;
    }
}