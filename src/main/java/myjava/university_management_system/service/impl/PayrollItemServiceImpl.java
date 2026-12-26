package myjava.university_management_system.service.impl;

import myjava.university_management_system.dto.payroll.PayrollItemDto;
import myjava.university_management_system.model.payroll.PayrollItem;
import myjava.university_management_system.repository.PayrollItemRepository;
import myjava.university_management_system.service.PayrollItemService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class PayrollItemServiceImpl implements PayrollItemService {

    private final PayrollItemRepository repository;

    public PayrollItemServiceImpl(PayrollItemRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<PayrollItemDto> findAll() {
        return repository.findAllByOrderByPayrollItemIdDesc().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<PayrollItemDto> findByRun(Long payrollRunId) {
        return repository.findByPayrollRunIdOrderByPayrollItemIdAsc(payrollRunId).stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public PayrollItemDto create(PayrollItemDto dto) {
        PayrollItem e = new PayrollItem();
        e.setPayrollRunId(dto.getPayrollRunId());
        e.setEmployeeId(dto.getEmployeeId());
        e.setDepartmentNameSnapshot(dto.getDepartmentNameSnapshot());
        e.setJobTitleSnapshot(dto.getJobTitleSnapshot());
        e.setBankNameSnapshot(dto.getBankNameSnapshot());
        e.setBankAccountSnapshot(dto.getBankAccountSnapshot());
        BigDecimal base = dto.getBaseSalarySnapshot() == null ? BigDecimal.ZERO : dto.getBaseSalarySnapshot();
        e.setBaseSalarySnapshot(base);
        e.setPresentDays(dto.getPresentDays() == null ? BigDecimal.ZERO : dto.getPresentDays());
        e.setPaidLeaveDays(dto.getPaidLeaveDays() == null ? BigDecimal.ZERO : dto.getPaidLeaveDays());
        e.setUnpaidAbsentDays(dto.getUnpaidAbsentDays() == null ? BigDecimal.ZERO : dto.getUnpaidAbsentDays());
        e.setOtHours(dto.getOtHours() == null ? BigDecimal.ZERO : dto.getOtHours());
        e.setOtPay(dto.getOtPay() == null ? BigDecimal.ZERO : dto.getOtPay());
        e.setAllowanceBonus(dto.getAllowanceBonus() == null ? BigDecimal.ZERO : dto.getAllowanceBonus());
        e.setAbsenceDeduction(dto.getAbsenceDeduction() == null ? BigDecimal.ZERO : dto.getAbsenceDeduction());
        e.setTaxOtherDeduction(dto.getTaxOtherDeduction() == null ? BigDecimal.ZERO : dto.getTaxOtherDeduction());
        BigDecimal net = base.add(e.getOtPay()).add(e.getAllowanceBonus())
                .subtract(e.getAbsenceDeduction()).subtract(e.getTaxOtherDeduction());
        if (net.compareTo(BigDecimal.ZERO) < 0) {
            net = BigDecimal.ZERO;
        }
        e.setNetSalary(net.setScale(2, RoundingMode.HALF_UP));
        e.setCurrencyCode(dto.getCurrencyCode() == null || dto.getCurrencyCode().isBlank() ? "USD" : dto.getCurrencyCode());
        e.setStatus("ACTIVE");
        e.setAdjustmentNote(dto.getAdjustmentNote());
        return toDto(repository.save(e));
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    private PayrollItemDto toDto(PayrollItem e) {
        PayrollItemDto dto = new PayrollItemDto();
        dto.setPayrollItemId(e.getPayrollItemId());
        dto.setPayrollRunId(e.getPayrollRunId());
        dto.setEmployeeId(e.getEmployeeId());
        dto.setDepartmentNameSnapshot(e.getDepartmentNameSnapshot());
        dto.setJobTitleSnapshot(e.getJobTitleSnapshot());
        dto.setBankNameSnapshot(e.getBankNameSnapshot());
        dto.setBankAccountSnapshot(e.getBankAccountSnapshot());
        dto.setBaseSalarySnapshot(e.getBaseSalarySnapshot());
        dto.setPresentDays(e.getPresentDays());
        dto.setPaidLeaveDays(e.getPaidLeaveDays());
        dto.setUnpaidAbsentDays(e.getUnpaidAbsentDays());
        dto.setOtHours(e.getOtHours());
        dto.setOtPay(e.getOtPay());
        dto.setAllowanceBonus(e.getAllowanceBonus());
        dto.setAbsenceDeduction(e.getAbsenceDeduction());
        dto.setTaxOtherDeduction(e.getTaxOtherDeduction());
        dto.setNetSalary(e.getNetSalary());
        dto.setCurrencyCode(e.getCurrencyCode());
        dto.setStatus(e.getStatus());
        dto.setAdjustmentNote(e.getAdjustmentNote());
        return dto;
    }
}